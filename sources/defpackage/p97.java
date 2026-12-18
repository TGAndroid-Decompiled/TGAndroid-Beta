package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.metrics.LogSessionId;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class p97 implements qm6, x32, kpb, do2, i85, j85, gk9, qo8 {
    public static int e;
    public static volatile p97 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final o23 n = new o23((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final f43 s = new Object();
    public static final byte[] w = new byte[0];
    public static final lm6 x = new lm6(0, -9223372036854775807L);
    public static final lm6 y = new lm6(2, -9223372036854775807L);
    public static final lm6 H = new lm6(3, -9223372036854775807L);

    public p97(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        c97 c97Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = mzb.b;
                    Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent.setPackage(context.getPackageName());
                    List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
                    if (queryBroadcastReceivers.size() == 1) {
                        ActivityInfo activityInfo = queryBroadcastReceivers.get(0).activityInfo;
                        componentName2 = new ComponentName(activityInfo.packageName, activityInfo.name);
                    } else if (queryBroadcastReceivers.size() > 1) {
                        Log.w("MediaButtonReceiver", "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null.");
                    }
                    componentName = componentName2;
                    if (componentName == null) {
                        Log.w("MediaSessionCompat", "Couldn't find a unique registered media button receiver in the given context.");
                    }
                }
                if (componentName != null && pendingIntent == null) {
                    Intent intent2 = new Intent("android.intent.action.MEDIA_BUTTON");
                    intent2.setComponent(componentName);
                    if (Build.VERSION.SDK_INT >= 31) {
                        i = 33554432;
                    } else {
                        i = 0;
                    }
                    pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, i);
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    c97Var = new c97(context, str);
                    this.b = c97Var;
                } else if (i3 >= 28) {
                    c97Var = new c97(context, str);
                    this.b = c97Var;
                } else {
                    c97Var = new c97(context, str);
                    this.b = c97Var;
                }
                c97 c97Var2 = c97Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                q0(new b97((byte) 1), new Handler(mainLooper));
                c97Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new bb4(context, c97Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            nn6.k("tag must not be null or empty");
            throw null;
        }
        nn6.k("context must not be null");
        throw null;
    }

    public static void B(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(p97.class.getClassLoader());
        }
    }

    public static Bundle E0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        B(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static p97 T(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new p97(context);
                }
            }
        }
        return f;
    }

    public static void h0(wk4 wk4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                wk4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void m0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void s() {
        if (!((Boolean) new e43(0, s, f43.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void v() {
        if (!((Boolean) new e43(0, s, f43.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    @Override
    public final boolean A() {
        return true;
    }

    public final void A0(nm6 nm6Var, km6 km6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        mm6 mm6Var = new mm6(this, myLooper, nm6Var, km6Var, i, SystemClock.elapsedRealtime());
        if (((mm6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        this.c = mm6Var;
        mm6Var.b();
    }

    public final FileOutputStream B0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            m0(file2, (File) this.b);
        }
        try {
            return new FileOutputStream(file);
        } catch (FileNotFoundException unused) {
            if (file.getParentFile().mkdirs()) {
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException e2) {
                    throw new IOException("Failed to create new file " + file, e2);
                }
            }
            wg.e(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void C(qw2 qw2Var) {
        uj6 uj6Var;
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (w97Var == null) {
            return;
        }
        H0();
        do {
            pw2 pw2Var = (pw2) qw2Var.c.poll();
            if (pw2Var == null) {
                qw2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            Q(qw2Var.a);
            atomicReference.set(pw2Var.run());
            uj6Var = (uj6) atomicReference.get();
        } while (uj6Var.isDone());
        uj6Var.b(new hq1(this, w97Var, qw2Var, (byte) 24), bu3.a);
    }

    public final void D(final v87 v87Var) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            final nv8 nv8Var = qw2Var.g;
            qw2Var.g = nv8.b;
            qw2Var.c.add(new pw2(v87Var, nv8Var) {
                public final v87 b;

                @Override
                public final uj6 run() {
                    w97 w97Var = (w97) ((WeakReference) p97.this.d).get();
                    if (w97Var != null) {
                        w97Var.n(this.b);
                    }
                    return jz5.b;
                }
            });
            if (qw2Var.f) {
                return;
            }
            qw2Var.f = true;
            C(qw2Var);
        }
    }

    public final void D0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            kf8 kf8Var = (kf8) this.b;
            co9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) kf8Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = c2d.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final void F0(boolean z, float f2) {
        c8[] c8VarArr = (c8[]) this.d;
        for (int i = 0; i < c8VarArr.length; i++) {
            if (z && ((i == 0 && Math.abs(f2 - 0.2f) < 0.01f) || ((i == 1 && Math.abs(f2 - 0.5f) < 0.1f) || ((i == 2 && Math.abs(f2 - 1.0f) < 0.1f) || ((i == 3 && Math.abs(f2 - 1.5f) < 0.1f) || (i == 4 && Math.abs(f2 - 2.0f) < 0.1f)))))) {
                c8VarArr[i].d(-9718023, -9718023);
            } else {
                c8VarArr[i].d(-328966, -328966);
            }
        }
        ((x7) this.c).e(true, f2);
    }

    @Override
    public final synchronized void G() {
        ((sw6) this.c).G();
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        ptb ptbVar;
        String str = (String) this.c;
        ht0 ht0Var = (ht0) this.d;
        long j3 = ht0Var.d;
        d42 d42Var = (d42) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof p07) {
                    aqb l = aqb.l((p07) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    qtb D = qtb.D(ht0Var.a.getParentActivity(), ht0Var.b);
                    RectF rectF = D.L;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (ep7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.z0 = j3;
                            D.A0 = str;
                            D.y0 = false;
                            D.e = false;
                            D.G2 = false;
                            if (windowManager != null && (ptbVar = D.n) != null && ptbVar.getParent() == null) {
                                cm.v3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.O1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.S1 = l.K ? 1 : 0;
                            D.w0.g = false;
                            D.N = false;
                            Point point = cm.q;
                            rectF.set(0.0f, cm.M(100.0f), point.x, cm.M(100.0f) + point.y);
                            D.K = cm.M(8.0f);
                            D.r.c();
                            etb etbVar = D.l0;
                            boolean z5 = D.N;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            etbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.O = 0.0f;
                            cm.h2(D.b);
                            aqb aqbVar = D.O1;
                            if (aqbVar != null) {
                                D.g1.setText(aqbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.f1.b(false, false);
                            D.f1.b(true, true);
                            D.e(1.0f, true, new zrb(D, (byte) 26));
                            D.b();
                        }
                    }
                    cm.g3(new us0(d42Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final java.lang.Object H(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.H(android.graphics.Bitmap):java.lang.Object");
    }

    public final void H0() {
        boolean z;
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (w97Var != null) {
            if (Looper.myLooper() == w97Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
        }
    }

    public ml0 I() {
        int[] iArr;
        nu6 nu6Var = (nu6) this.b;
        int i = nu6Var.a;
        int i2 = nu6Var.b;
        ml0 ml0Var = new ml0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i3 >= 32) {
                break;
            }
            iArr[i3] = 0;
            i3++;
        }
        for (int i4 = 1; i4 < 5; i4++) {
            byte[] b = nu6Var.b((i2 * i4) / 5, (byte[]) this.c);
            int i5 = (i << 2) / 5;
            for (int i6 = i / 5; i6 < i5; i6++) {
                int i7 = (b[i6] & 255) >> 3;
                iArr[i7] = iArr[i7] + 1;
            }
        }
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            if (i12 > i8) {
                i10 = i11;
                i8 = i12;
            }
            if (i12 > i9) {
                i9 = i12;
            }
        }
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i15 - i10;
            int i17 = iArr[i15] * i16 * i16;
            if (i17 > i14) {
                i13 = i15;
                i14 = i17;
            }
        }
        if (i10 <= i13) {
            int i18 = i10;
            i10 = i13;
            i13 = i18;
        }
        if (i10 - i13 > length / 16) {
            int i19 = i10 - 1;
            int i20 = -1;
            int i21 = i19;
            while (i19 > i13) {
                int i22 = i19 - i13;
                int i23 = (i9 - iArr[i19]) * (i10 - i19) * i22 * i22;
                if (i23 > i20) {
                    i21 = i19;
                    i20 = i23;
                }
                i19--;
            }
            int i24 = i21 << 3;
            byte[] a = nu6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        ml0Var.c(i27, i25);
                    }
                }
            }
            return ml0Var;
        }
        throw d18.a();
    }

    @Override
    public final void J() {
        ((j62) this.c).i0.D();
    }

    @Override
    public final boolean J0() {
        return true;
    }

    public final View L(int i) {
        return ((RecyclerView) ((kf8) this.b).b).getChildAt(U(i));
    }

    public final int M() {
        return ((RecyclerView) ((kf8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override
    public final void N(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            j62 j62Var = (j62) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            d42 d42Var = j62Var.d;
            if (!hashMap.isEmpty() && j62Var.i0 != null && !j62Var.c0) {
                j62Var.c0 = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof p07) {
                        p07 p07Var = (p07) obj;
                        String str2 = p07Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = p07Var.I;
                        }
                        obj2.e = p07Var.c;
                        obj2.f = p07Var.g;
                        obj2.k = p07Var.s;
                        obj2.o = p07Var.b;
                        CharSequence charSequence = p07Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = p07Var.n;
                        obj2.j = p07Var.r;
                        obj2.h = p07Var.x;
                    }
                }
                ek.X(d42Var.Q2, d42Var.j0(), arrayList2.size() + d42Var.e0(), new v52(j62Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    @Override
    public final synchronized void O0() {
        ((sw6) this.c).O0();
        k85 k85Var = (k85) this.b;
        Objects.requireNonNull(k85Var);
        ((pyc) this.d).f(new ng1(k85Var, (byte) 0), true);
    }

    public final uz5 P() {
        H0();
        return uz5.q(((rt) this.b).values());
    }

    public final v87 Q(Object obj) {
        H0();
        return (v87) ((rt) this.b).get(obj);
    }

    public final long R() {
        tf3 tf3Var = (tf3) this.d;
        if (tf3Var != null) {
            return tf3Var.d;
        }
        return -1L;
    }

    @Override
    public final boolean S() {
        return false;
    }

    public final int U(int i) {
        mk2 mk2Var = (mk2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((kf8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int z = i - (i2 - mk2Var.z(i2));
                if (z == 0) {
                    while (mk2Var.F(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += z;
            }
            return -1;
        }
        return -1;
    }

    public final s01 V(v87 v87Var) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            return qw2Var.b;
        }
        return null;
    }

    public final View W(int i) {
        return ((RecyclerView) ((kf8) this.b).b).getChildAt(i);
    }

    public final int X() {
        return ((RecyclerView) ((kf8) this.b).b).getChildCount();
    }

    public final boolean Y() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void Z(View view) {
        ((ArrayList) this.d).add(view);
        kf8 kf8Var = (kf8) this.b;
        co9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) kf8Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = c2d.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = c2d.a;
            view2.setImportantForAccessibility(4);
        }
    }

    @Override
    public final synchronized void Z0(l85 l85Var, long j) {
        ((sw6) this.c).v(l85Var, j);
    }

    @Override
    public final we3 a(ew4 ew4Var, LogSessionId logSessionId) {
        we3 a = ((pf3) this.b).a(ew4Var, logSessionId);
        this.c = a.c();
        return a;
    }

    public final void a0(defpackage.ab3 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.cc9 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.a0(ab3, android.net.Uri, java.util.Map, long, long, cc9):void");
    }

    @Override
    public final boolean b() {
        return ((pf3) this.b).b();
    }

    public final boolean b0(v87 v87Var) {
        H0();
        if (((rt) this.c).get(v87Var) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final boolean c0() {
        if (((mm6) this.c) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final we3 d(ew4 ew4Var, LogSessionId logSessionId) {
        we3 d = ((pf3) this.b).d(ew4Var, logSessionId);
        this.d = d.c();
        return d;
    }

    public final boolean d0(v87 v87Var, int i) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        w97 w97Var = (w97) ((WeakReference) this.d).get();
        if (qw2Var != null && qw2Var.e.a(i) && w97Var != null) {
            w97Var.t();
            if (w97Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(Object obj, v87 v87Var, nqa nqaVar, nv8 nv8Var) {
        rt rtVar = (rt) this.c;
        H0();
        v87 Q = Q(obj);
        if (Q == null) {
            ((rt) this.b).put(obj, v87Var);
            uac uacVar = uac.a;
            ykc ykcVar = ykc.b;
            w97 w97Var = (w97) ((WeakReference) this.d).get();
            if (w97Var != null) {
                w97Var.t();
                cw8 cw8Var = w97Var.t;
                uacVar = cw8Var.T0();
                if (cw8Var.m0(30)) {
                    ykcVar = cw8Var.f0();
                }
            }
            rtVar.put(v87Var, new qw2(obj, new s01((byte) 3), nqaVar, nv8Var, uacVar, ykcVar));
            return;
        }
        qw2 qw2Var = (qw2) rtVar.get(Q);
        qw2Var.getClass();
        qw2Var.d = nqaVar;
        qw2Var.e = nv8Var;
    }

    public final boolean e0(v87 v87Var, int i) {
        boolean z;
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            nqa nqaVar = qw2Var.d;
            nqaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            nif.e("Use contains(Command) for custom command", z);
            for (mqa mqaVar : nqaVar.a) {
                if (mqaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final boolean f0(v87 v87Var, mqa mqaVar) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            g06 g06Var = qw2Var.d.a;
            mqaVar.getClass();
            if (g06Var.contains(mqaVar) || rq2.i(mqaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            mm6 mm6Var = (mm6) this.c;
            if (mm6Var != null) {
                int i = mm6Var.a;
                IOException iOException2 = mm6Var.e;
                if (iOException2 != null && mm6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final void g0(l85 l85Var) {
        ((pyc) this.d).f(new mg1(this, l85Var, (byte) 0), true);
    }

    @Override
    public final synchronized void h() {
        ((sw6) this.c).x();
    }

    public final void i(v87 v87Var, int i, pw2 pw2Var) {
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).get(v87Var);
        if (qw2Var != null) {
            nv8 nv8Var = qw2Var.g;
            nv8Var.getClass();
            mv8 mv8Var = new mv8(nv8Var);
            mv8Var.a.b(i);
            qw2Var.g = mv8Var.b();
            qw2Var.c.add(pw2Var);
        }
    }

    public final void i0(om6 om6Var) {
        pp9 pp9Var = (pp9) this.b;
        mm6 mm6Var = (mm6) this.c;
        if (mm6Var != null) {
            mm6Var.a(true);
        }
        if (om6Var != null) {
            pp9Var.execute(new rz3(om6Var, (byte) 24));
        }
        wd5 wd5Var = pp9Var.b;
        pp9Var.a.shutdown();
    }

    public final void j(dl2 dl2Var) {
        if (((al2) this.b) == null) {
            this.b = new al2();
        }
        for (int i = 0; i < dl2Var.a.size(); i++) {
            al2 al2Var = (al2) this.b;
            cl2 b = dl2Var.b(i);
            al2Var.h.put(b.d, b);
            al2Var.g();
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((mk2) this.c).I();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((kf8) this.b).b;
            if (size < 0) {
                break;
            }
            co9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = c2d.a;
                    view.setImportantForAccessibility(i2);
                }
                X.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    public final void k(int i, View view, boolean z) {
        int U;
        RecyclerView recyclerView = (RecyclerView) ((kf8) this.b).b;
        if (i < 0) {
            U = recyclerView.getChildCount();
        } else {
            U = U(i);
        }
        ((mk2) this.c).G(U, z);
        if (z) {
            Z(view);
        }
        recyclerView.addView(view, U);
        co9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        gn9 gn9Var = recyclerView.x;
        if (gn9Var != null && X != null) {
            gn9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pn9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void k0(v87 v87Var) {
        ArrayList arrayList;
        H0();
        qw2 qw2Var = (qw2) ((rt) this.c).remove(v87Var);
        if (qw2Var != null) {
            ((rt) this.b).remove(qw2Var.a);
            s01 s01Var = qw2Var.b;
            synchronized (s01Var.c) {
                s01Var.b = true;
                arrayList = new ArrayList(((rt) s01Var.d).values());
                ((rt) s01Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jpa) obj).o();
            }
            w97 w97Var = (w97) ((WeakReference) this.d).get();
            if (w97Var != null && !w97Var.i()) {
                ovc.c0(w97Var.l, new nw2(w97Var, v87Var, (byte) 0));
            }
        }
    }

    public final void l(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int U;
        RecyclerView recyclerView = (RecyclerView) ((kf8) this.b).b;
        if (i < 0) {
            U = recyclerView.getChildCount();
        } else {
            U = U(i);
        }
        ((mk2) this.c).G(U, z);
        if (z) {
            Z(view);
        }
        co9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, U, layoutParams);
    }

    public final void l0(dl2 dl2Var) {
        if (((al2) this.b) != null) {
            for (int i = 0; i < dl2Var.a.size(); i++) {
                al2 al2Var = (al2) this.b;
                al2Var.h.remove(dl2Var.b(i).d);
                al2Var.g();
            }
        }
    }

    @Override
    public final void m(ArrayList arrayList) {
        pe1 pe1Var = (pe1) this.c;
        if (pe1Var.getParent() == null) {
            ((ke1) this.d).b.r();
        } else {
            pe1Var.setSegments(arrayList);
        }
    }

    public final nc0 n() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((i29) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new nc0((String) this.b, (byte[]) this.c, (i29) this.d);
        }
        wzb.b("Missing required properties:".concat(str));
        return null;
    }

    public final void o() {
        mm6 mm6Var = (mm6) this.c;
        mm6Var.getClass();
        mm6Var.a(false);
    }

    public final void o0(boolean z) {
        ((c97) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw ny6.j(it);
    }

    @Override
    public final void p(long j, long j2, boolean z) {
        ((le1) this.b).i(j, j2, z);
    }

    public final void p0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            ild.c("Null backendName");
        }
    }

    public final void q0(b97 b97Var, Handler handler) {
        c97 c97Var = (c97) this.b;
        if (b97Var == null) {
            c97Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        c97Var.d(b97Var, handler);
    }

    @Override
    public final void r() {
        ke1 ke1Var = (ke1) this.d;
        je1 je1Var = ke1Var.a;
        le1 le1Var = ke1Var.c;
        if (le1Var != null) {
            le1Var.e();
            ke1Var.c = null;
        }
        pe1 pe1Var = (pe1) this.c;
        if (pe1Var.getParent() != null) {
            je1Var.w0(pe1Var);
        }
        new d51(je1Var.u(), je1Var.z()).Q(2131624012, 36, on6.M0(2131744230, null)).k(true);
    }

    public final void r0(xk2 xk2Var) {
        dl2 dl2Var;
        dl2 dl2Var2 = (dl2) this.c;
        if (dl2Var2 != null && ((xk2) this.d) == null && xk2Var != null) {
            j(dl2Var2);
        }
        if (((xk2) this.d) != null && (dl2Var = (dl2) this.c) != null && xk2Var == null) {
            l0(dl2Var);
        }
        xk2 xk2Var2 = (xk2) this.d;
        if (xk2Var2 != null) {
            tp9 tp9Var = xk2Var2.a;
            mif.e("Must be called from the main thread.");
            tp9Var.i.remove(xk2Var2);
        }
        if (xk2Var != null) {
            xk2Var.a.p(xk2Var);
            dl2 dl2Var3 = (dl2) this.c;
            if (dl2Var3 != null) {
                xk2Var.d = dl2Var3;
                xk2Var.g = 0;
                xk2Var.h = 0;
                xk2Var.p();
            }
        }
        this.d = xk2Var;
    }

    public final void t0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        c97 c97Var = (c97) this.b;
        c97Var.h = mediaMetadataCompat;
        MediaSession mediaSession = c97Var.a;
        if (mediaMetadataCompat == null) {
            mediaMetadata = null;
        } else {
            if (mediaMetadataCompat.b == null) {
                Parcel obtain = Parcel.obtain();
                mediaMetadataCompat.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
                obtain.recycle();
            }
            mediaMetadata = mediaMetadataCompat.b;
        }
        mediaSession.setMetadata(mediaMetadata);
    }

    public final String toString() {
        switch (this.a) {
            case 24:
                return ((mk2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    public final void u0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void v0(ArrayList arrayList) {
        int i = 0;
        if (arrayList != null) {
            HashSet hashSet = new HashSet();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) obj;
                if (mediaSessionCompat$QueueItem != null) {
                    long j = mediaSessionCompat$QueueItem.b;
                    if (hashSet.contains(Long.valueOf(j))) {
                        Log.e("MediaSessionCompat", ny6.l(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    nn6.k("queue shouldn't have null items");
                    return;
                }
            }
        }
        c97 c97Var = (c97) this.b;
        MediaSession mediaSession = c97Var.a;
        c97Var.g = arrayList;
        if (arrayList == null) {
            mediaSession.setQueue(null);
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem2 = (MediaSessionCompat$QueueItem) obj2;
            MediaSession.QueueItem queueItem = mediaSessionCompat$QueueItem2.c;
            if (queueItem == null) {
                queueItem = l97.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w(int i) {
        co9 X;
        int U = U(i);
        ((mk2) this.c).H(U);
        RecyclerView recyclerView = (RecyclerView) ((kf8) this.b).b;
        View childAt = recyclerView.getChildAt(U);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, U);
    }

    public final void x(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (z06.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    y((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final Object y(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (vnf.b()) {
            try {
                vnf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                z06 z06Var = (z06) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = z06Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            y(cls2, hashSet);
                        }
                    }
                }
                obj = z06Var.b((Context) this.d);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } else {
                obj = hashMap.get(cls);
            }
            return obj;
        }
        String name = cls.getName();
        throw new IllegalStateException("Cannot initialize " + name + ". Cycle detected.");
    }

    public final void y0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.y0(int):void");
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        wk9 wk9Var;
        float f2;
        float f3;
        boolean z3;
        zw1 zw1Var = (zw1) this.d;
        ch0 R6 = zw1Var.R6(((ug7) this.b).f1(), true);
        tk9 tk9Var = null;
        if (R6 instanceof bf2) {
            wk9Var = ((bf2) R6).R;
        } else if (R6 instanceof hn1) {
            wk9Var = ((hn1) R6).d0;
        } else {
            wk9Var = null;
        }
        if (wk9Var != null) {
            tk9Var = wk9Var.k(vk9Var);
        }
        if (tk9Var != null) {
            f3 = (tk9Var.A / 2.0f) + wk9Var.c + tk9Var.x;
            f2 = (tk9Var.z / 2.0f) + wk9Var.b + tk9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (vk9Var != null && vk9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        zw1Var.Ab(R6, (ug7) this.b, (hk9) this.c, view, f2, f3, vk9Var, false, z3, z2, false);
    }

    public final void z0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.z0(int):void");
    }

    @Override
    public final void O() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void t(Editable editable) {
    }

    @Override
    public final void w0(Object obj) {
    }

    public p97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public p97(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public p97(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public p97(CastDevice castDevice, u7g u7gVar) {
        this.a = (byte) 17;
        mif.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = u7gVar;
    }

    public p97(nhc nhcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = nhcVar;
    }

    public p97(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new d43(executorService);
        this.c = new d43(executorService);
        Tasks.forResult(null);
        this.d = new d43(executorService2);
    }

    public p97(nu6 nu6Var) {
        this.a = (byte) 4;
        this.b = nu6Var;
        this.c = w;
        this.d = new int[32];
    }

    public p97(kf8 kf8Var) {
        this.a = (byte) 24;
        this.b = kf8Var;
        this.c = new mk2((byte) 0);
        this.d = new ArrayList();
    }

    public p97(wk4 wk4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = wk4Var;
    }

    public p97(e85 e85Var, k85 k85Var, k85 k85Var2, pyc pycVar) {
        this.a = (byte) 19;
        nif.h(k85Var != k85Var2, "Creating a self loop in the chain: %s", k85Var);
        this.b = k85Var;
        this.c = new sw6(e85Var, k85Var2, pycVar);
        this.d = pycVar;
    }

    public p97(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public p97(w97 w97Var) {
        this.a = (byte) 28;
        this.b = new j3b(0);
        this.c = new j3b(0);
        this.d = new WeakReference(w97Var);
    }

    public p97(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public p97(byte[] bArr, uj6 uj6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = uj6Var;
    }

    public p97(o57 o57Var, uj6 uj6Var) {
        this.a = (byte) 12;
        this.b = o57Var.k;
        this.c = o57Var.n;
        this.d = uj6Var;
    }

    public p97(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p97.<init>(java.lang.String):void");
    }

    public p97(ha5 ha5Var) {
        this.a = (byte) 6;
        this.b = ha5Var;
        this.c = Choreographer.getInstance();
        this.d = new po(this, (byte) 0);
    }

    public p97(j62 j62Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 22;
        this.c = j62Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public p97(byte b) {
        this.a = b;
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
