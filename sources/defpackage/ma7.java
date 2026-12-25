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
public class ma7 implements wn6, s42, mqb, dp2, p95, q95, al9, ep8 {
    public static int e;
    public static volatile ma7 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final o33 n = new o33((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final g53 s = new Object();
    public static final byte[] w = new byte[0];
    public static final rn6 x = new rn6(0, -9223372036854775807L);
    public static final rn6 y = new rn6(2, -9223372036854775807L);
    public static final rn6 H = new rn6(3, -9223372036854775807L);

    public ma7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        z97 z97Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = h0c.b;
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
                    z97Var = new z97(context, str);
                    this.b = z97Var;
                } else if (i3 >= 28) {
                    z97Var = new z97(context, str);
                    this.b = z97Var;
                } else {
                    z97Var = new z97(context, str);
                    this.b = z97Var;
                }
                z97 z97Var2 = z97Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                s0(new y97((byte) 1), new Handler(mainLooper));
                z97Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new yi4(context, z97Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            to6.k("tag must not be null or empty");
            throw null;
        }
        to6.k("context must not be null");
        throw null;
    }

    public static void C(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(ma7.class.getClassLoader());
        }
    }

    public static Bundle F0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static ma7 T(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new ma7(context);
                }
            }
        }
        return f;
    }

    public static void k0(yl4 yl4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                yl4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void p0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void q() {
        if (!((Boolean) new f53(0, s, g53.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void r() {
        if (!((Boolean) new f53(0, s, g53.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void B() {
        switch (this.a) {
            case 14:
                if1 if1Var = (if1) this.d;
                hf1 hf1Var = if1Var.a;
                jf1 jf1Var = if1Var.c;
                if (jf1Var != null) {
                    jf1Var.e();
                    if1Var.c = null;
                }
                nf1 nf1Var = (nf1) this.c;
                if (nf1Var.getParent() != null) {
                    hf1Var.B0(nf1Var);
                }
                new b61(hf1Var.t(), hf1Var.u()).Q(2131624012, 36, uo6.M0(2131744159, null)).k(true);
                return;
            default:
                if (((sb2) this.b).c == ((rqb[]) this.c)[0]) {
                    tb2.e((View) this.d);
                    return;
                }
                return;
        }
    }

    public final void B0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.B0(int):void");
    }

    public final void C0(tn6 tn6Var, qn6 qn6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        sn6 sn6Var = new sn6(this, myLooper, tn6Var, qn6Var, i, SystemClock.elapsedRealtime());
        if (((sn6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        this.c = sn6Var;
        sn6Var.b();
    }

    public final void D(rx2 rx2Var) {
        bl6 bl6Var;
        ta7 ta7Var = (ta7) ((WeakReference) this.d).get();
        if (ta7Var == null) {
            return;
        }
        J0();
        do {
            qx2 qx2Var = (qx2) rx2Var.c.poll();
            if (qx2Var == null) {
                rx2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            R(rx2Var.a);
            atomicReference.set(qx2Var.run());
            bl6Var = (bl6) atomicReference.get();
        } while (bl6Var.isDone());
        bl6Var.b(new hr1(this, ta7Var, rx2Var, (byte) 25), gv3.a);
    }

    public final FileOutputStream D0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            p0(file2, (File) this.b);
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
            a00.e(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void E(final s97 s97Var) {
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).get(s97Var);
        if (rx2Var != null) {
            final aw8 aw8Var = rx2Var.g;
            rx2Var.g = aw8.b;
            rx2Var.c.add(new qx2(s97Var, aw8Var) {
                public final s97 b;

                @Override
                public final bl6 run() {
                    ta7 ta7Var = (ta7) ((WeakReference) ma7.this.d).get();
                    if (ta7Var != null) {
                        ta7Var.n(this.b);
                    }
                    return m06.b;
                }
            });
            if (rx2Var.f) {
                return;
            }
            rx2Var.f = true;
            D(rx2Var);
        }
    }

    public final void E0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            ef9 ef9Var = (ef9) this.b;
            vo9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) ef9Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = b3d.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    public final java.lang.Object F(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.F(android.graphics.Bitmap):java.lang.Object");
    }

    public mm0 G() {
        int[] iArr;
        uv6 uv6Var = (uv6) this.b;
        int i = uv6Var.a;
        int i2 = uv6Var.b;
        mm0 mm0Var = new mm0(i, i2);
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
            byte[] b = uv6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = uv6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        mm0Var.c(i27, i25);
                    }
                }
            }
            return mm0Var;
        }
        throw e28.a();
    }

    @Override
    public final synchronized void G0(s95 s95Var, long j) {
        ((rlc) this.c).s(s95Var, j);
    }

    public final void H0(boolean z, float f2) {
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
    public final void I() {
        ((e72) this.c).i0.E();
    }

    @Override
    public final void I0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        tub tubVar;
        String str = (String) this.c;
        gu0 gu0Var = (gu0) this.d;
        long j3 = gu0Var.d;
        y42 y42Var = (y42) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var.s1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof l17) {
                    crb l = crb.l((l17) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    uub D = uub.D(gu0Var.a.getParentActivity(), gu0Var.b);
                    RectF rectF = D.L;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (cq7.w1(i5).B2()) {
                            i5.b(i5);
                        } else {
                            D.z0 = j3;
                            D.A0 = str;
                            D.y0 = false;
                            D.e = false;
                            D.G2 = false;
                            if (windowManager != null && (tubVar = D.n) != null && tubVar.getParent() == null) {
                                cn.w3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.O1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.S1 = l.K ? 1 : 0;
                            D.w0.g = false;
                            D.N = false;
                            Point point = cn.q;
                            rectF.set(0.0f, cn.M(100.0f), point.x, cn.M(100.0f) + point.y);
                            D.K = cn.M(8.0f);
                            D.r.c();
                            hub hubVar = D.l0;
                            boolean z5 = D.N;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            hubVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.O = 0.0f;
                            cn.i2(D.b);
                            crb crbVar = D.O1;
                            if (crbVar != null) {
                                D.g1.setText(crbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.f1.b(false, false);
                            D.f1.b(true, true);
                            D.e(1.0f, true, new dtb(D, (byte) 27));
                            D.b();
                        }
                    }
                    cn.h3(new tt0(y42Var, (byte) 0), 400L);
                }
            }
        }
    }

    @Override
    public final synchronized void J() {
        ((rlc) this.c).J();
    }

    public final void J0() {
        boolean z;
        ta7 ta7Var = (ta7) ((WeakReference) this.d).get();
        if (ta7Var != null) {
            if (Looper.myLooper() == ta7Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
        }
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void L(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            e72 e72Var = (e72) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            y42 y42Var = e72Var.d;
            if (!hashMap.isEmpty() && e72Var.i0 != null && !e72Var.c0) {
                e72Var.c0 = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof l17) {
                        l17 l17Var = (l17) obj;
                        String str2 = l17Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = l17Var.I;
                        }
                        obj2.e = l17Var.c;
                        obj2.f = l17Var.g;
                        obj2.k = l17Var.s;
                        obj2.o = l17Var.b;
                        CharSequence charSequence = l17Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = l17Var.n;
                        obj2.j = l17Var.r;
                        obj2.h = l17Var.x;
                    }
                }
                el.X(y42Var.Q2, y42Var.j0(), arrayList2.size() + y42Var.e0(), new q62(e72Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    @Override
    public final boolean M0() {
        return true;
    }

    public final View N(int i) {
        return ((RecyclerView) ((ef9) this.b).b).getChildAt(U(i));
    }

    public final int O() {
        return ((RecyclerView) ((ef9) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final x06 P() {
        J0();
        return x06.q(((ru) this.b).values());
    }

    @Override
    public final boolean Q() {
        return false;
    }

    public final s97 R(Object obj) {
        J0();
        return (s97) ((ru) this.b).get(obj);
    }

    public final long S() {
        vg3 vg3Var = (vg3) this.d;
        if (vg3Var != null) {
            return vg3Var.d;
        }
        return -1L;
    }

    @Override
    public final synchronized void T0() {
        ((rlc) this.c).T0();
        r95 r95Var = (r95) this.b;
        Objects.requireNonNull(r95Var);
        ((ozc) this.d).f(new jh1(r95Var, (byte) 0), true);
    }

    public final int U(int i) {
        nl2 nl2Var = (nl2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((ef9) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int C = i - (i2 - nl2Var.C(i2));
                if (C == 0) {
                    while (nl2Var.F(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += C;
            }
            return -1;
        }
        return -1;
    }

    public final r11 V(s97 s97Var) {
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).get(s97Var);
        if (rx2Var != null) {
            return rx2Var.b;
        }
        return null;
    }

    public final View W(int i) {
        return ((RecyclerView) ((ef9) this.b).b).getChildAt(i);
    }

    public final int X() {
        return ((RecyclerView) ((ef9) this.b).b).getChildCount();
    }

    @Override
    public final void Y(s95 s95Var) {
        ((ozc) this.d).f(new ih1(this, s95Var, (byte) 0), true);
    }

    public final boolean Z() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final xf3 a(gx4 gx4Var, LogSessionId logSessionId) {
        xf3 a = ((rg3) this.b).a(gx4Var, logSessionId);
        this.c = a.c();
        return a;
    }

    public final void a0(View view) {
        ((ArrayList) this.d).add(view);
        ef9 ef9Var = (ef9) this.b;
        vo9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) ef9Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = b3d.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = b3d.a;
            view2.setImportantForAccessibility(4);
        }
    }

    @Override
    public final boolean b() {
        return ((rg3) this.b).b();
    }

    public final void b0(defpackage.cc3 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.uc9 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.b0(cc3, android.net.Uri, java.util.Map, long, long, uc9):void");
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final boolean c0(s97 s97Var) {
        J0();
        if (((ru) this.c).get(s97Var) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final xf3 d(gx4 gx4Var, LogSessionId logSessionId) {
        xf3 d = ((rg3) this.b).d(gx4Var, logSessionId);
        this.d = d.c();
        return d;
    }

    public final boolean d0() {
        if (((sn6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void e(Object obj, s97 s97Var, era eraVar, aw8 aw8Var) {
        ru ruVar = (ru) this.c;
        J0();
        s97 R = R(obj);
        if (R == null) {
            ((ru) this.b).put(obj, s97Var);
            lbc lbcVar = lbc.a;
            tlc tlcVar = tlc.b;
            ta7 ta7Var = (ta7) ((WeakReference) this.d).get();
            if (ta7Var != null) {
                ta7Var.t();
                pw8 pw8Var = ta7Var.t;
                lbcVar = pw8Var.T0();
                if (pw8Var.m0(30)) {
                    tlcVar = pw8Var.f0();
                }
            }
            ruVar.put(s97Var, new rx2(obj, new r11((byte) 3), eraVar, aw8Var, lbcVar, tlcVar));
            return;
        }
        rx2 rx2Var = (rx2) ruVar.get(R);
        rx2Var.getClass();
        rx2Var.d = eraVar;
        rx2Var.e = aw8Var;
    }

    public final boolean e0(s97 s97Var, int i) {
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).get(s97Var);
        ta7 ta7Var = (ta7) ((WeakReference) this.d).get();
        if (rx2Var != null && rx2Var.e.a(i) && ta7Var != null) {
            ta7Var.t();
            if (ta7Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final boolean f0(s97 s97Var, int i) {
        boolean z;
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).get(s97Var);
        if (rx2Var != null) {
            era eraVar = rx2Var.d;
            eraVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            tjf.e("Use contains(Command) for custom command", z);
            for (dra draVar : eraVar.a) {
                if (draVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            sn6 sn6Var = (sn6) this.c;
            if (sn6Var != null) {
                int i = sn6Var.a;
                IOException iOException2 = sn6Var.e;
                if (iOException2 != null && sn6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final void h(ArrayList arrayList) {
        switch (this.a) {
            case 14:
                nf1 nf1Var = (nf1) this.c;
                if (nf1Var.getParent() == null) {
                    ((if1) this.d).b.u();
                    return;
                } else {
                    nf1Var.setSegments(arrayList);
                    return;
                }
            default:
                sb2 sb2Var = (sb2) this.b;
                View view = sb2Var.a;
                if (sb2Var.c == ((rqb[]) this.c)[0]) {
                    sb2Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final boolean h0(s97 s97Var, dra draVar) {
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).get(s97Var);
        if (rx2Var != null) {
            j16 j16Var = rx2Var.d.a;
            draVar.getClass();
            if (j16Var.contains(draVar) || sr2.i(draVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void i(s97 s97Var, int i, qx2 qx2Var) {
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).get(s97Var);
        if (rx2Var != null) {
            aw8 aw8Var = rx2Var.g;
            aw8Var.getClass();
            zv8 zv8Var = new zv8(aw8Var);
            zv8Var.a.b(i);
            rx2Var.g = zv8Var.b();
            rx2Var.c.add(qx2Var);
        }
    }

    public final void j(em2 em2Var) {
        if (((bm2) this.b) == null) {
            this.b = new bm2();
        }
        for (int i = 0; i < em2Var.a.size(); i++) {
            bm2 bm2Var = (bm2) this.b;
            dm2 d = em2Var.d(i);
            bm2Var.h.put(d.d, d);
            bm2Var.g();
        }
    }

    public final void k(int i, View view, boolean z) {
        int U;
        RecyclerView recyclerView = (RecyclerView) ((ef9) this.b).b;
        if (i < 0) {
            U = recyclerView.getChildCount();
        } else {
            U = U(i);
        }
        ((nl2) this.c).G(U, z);
        if (z) {
            a0(view);
        }
        recyclerView.addView(view, U);
        vo9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        zn9 zn9Var = recyclerView.x;
        if (zn9Var != null && X != null) {
            zn9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((io9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void l(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int U;
        RecyclerView recyclerView = (RecyclerView) ((ef9) this.b).b;
        if (i < 0) {
            U = recyclerView.getChildCount();
        } else {
            U = U(i);
        }
        ((nl2) this.c).G(U, z);
        if (z) {
            a0(view);
        }
        vo9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, U, layoutParams);
    }

    public final void l0(un6 un6Var) {
        hq9 hq9Var = (hq9) this.b;
        sn6 sn6Var = (sn6) this.c;
        if (sn6Var != null) {
            sn6Var.a(true);
        }
        if (un6Var != null) {
            hq9Var.execute(new x04(un6Var, (byte) 24));
        }
        bf5 bf5Var = hq9Var.b;
        hq9Var.a.shutdown();
    }

    @Override
    public final synchronized void m() {
        ((rlc) this.c).u();
    }

    public final void m0() {
        RecyclerView recyclerView;
        int i;
        ((nl2) this.c).I();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((ef9) this.b).b;
            if (size < 0) {
                break;
            }
            vo9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = b3d.a;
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

    public final void n0(s97 s97Var) {
        ArrayList arrayList;
        J0();
        rx2 rx2Var = (rx2) ((ru) this.c).remove(s97Var);
        if (rx2Var != null) {
            ((ru) this.b).remove(rx2Var.a);
            r11 r11Var = rx2Var.b;
            synchronized (r11Var.c) {
                r11Var.b = true;
                arrayList = new ArrayList(((ru) r11Var.d).values());
                ((ru) r11Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((aqa) obj).o();
            }
            ta7 ta7Var = (ta7) ((WeakReference) this.d).get();
            if (ta7Var != null && !ta7Var.i()) {
                swc.c0(ta7Var.l, new ox2(ta7Var, s97Var, (byte) 0));
            }
        }
    }

    public final nd0 o() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((v29) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new nd0((String) this.b, (byte[]) this.c, (v29) this.d);
        }
        qac.g("Missing required properties:".concat(str));
        return null;
    }

    public final void o0(em2 em2Var) {
        if (((bm2) this.b) != null) {
            for (int i = 0; i < em2Var.a.size(); i++) {
                bm2 bm2Var = (bm2) this.b;
                bm2Var.h.remove(em2Var.d(i).d);
                bm2Var.g();
            }
        }
    }

    public final void p() {
        sn6 sn6Var = (sn6) this.c;
        sn6Var.getClass();
        sn6Var.a(false);
    }

    public final void q0(boolean z) {
        ((z97) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw jz6.k(it);
    }

    public final void r0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            pod.j("Null backendName");
        }
    }

    public final void s0(y97 y97Var, Handler handler) {
        z97 z97Var = (z97) this.b;
        if (y97Var == null) {
            z97Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        z97Var.d(y97Var, handler);
    }

    public final void t(int i) {
        vo9 X;
        int U = U(i);
        ((nl2) this.c).H(U);
        RecyclerView recyclerView = (RecyclerView) ((ef9) this.b).b;
        View childAt = recyclerView.getChildAt(U);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, U);
    }

    public final void t0(yl2 yl2Var) {
        em2 em2Var;
        em2 em2Var2 = (em2) this.c;
        if (em2Var2 != null && ((yl2) this.d) == null && yl2Var != null) {
            j(em2Var2);
        }
        if (((yl2) this.d) != null && (em2Var = (em2) this.c) != null && yl2Var == null) {
            o0(em2Var);
        }
        yl2 yl2Var2 = (yl2) this.d;
        if (yl2Var2 != null) {
            lq9 lq9Var = yl2Var2.a;
            rjf.e("Must be called from the main thread.");
            lq9Var.i.remove(yl2Var2);
        }
        if (yl2Var != null) {
            yl2Var.a.p(yl2Var);
            em2 em2Var3 = (em2) this.c;
            if (em2Var3 != null) {
                yl2Var.d = em2Var3;
                yl2Var.g = 0;
                yl2Var.h = 0;
                yl2Var.p();
            }
        }
        this.d = yl2Var;
    }

    public final String toString() {
        switch (this.a) {
            case 25:
                return ((nl2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(o1 o1Var) {
        o1Var.run();
    }

    public final void u0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        z97 z97Var = (z97) this.b;
        z97Var.h = mediaMetadataCompat;
        MediaSession mediaSession = z97Var.a;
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

    public final void v(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (c26.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    x((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final void v0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.v0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override
    public final void w(long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                ((jf1) this.b).h(j, j2, z);
                return;
            default:
                return;
        }
    }

    public final void w0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", jz6.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    to6.k("queue shouldn't have null items");
                    return;
                }
            }
        }
        z97 z97Var = (z97) this.b;
        MediaSession mediaSession = z97Var.a;
        z97Var.g = arrayList;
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
                queueItem = ia7.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final Object x(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (bpf.b()) {
            try {
                bpf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                c26 c26Var = (c26) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = c26Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            x(cls2, hashSet);
                        }
                    }
                }
                obj = c26Var.b((Context) this.d);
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

    @Override
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        ql9 ql9Var;
        float f2;
        float f3;
        boolean z3;
        wx1 wx1Var = (wx1) this.d;
        di0 S6 = wx1Var.S6(((qh7) this.b).i1(), true);
        nl9 nl9Var = null;
        if (S6 instanceof dg2) {
            ql9Var = ((dg2) S6).R;
        } else if (S6 instanceof do1) {
            ql9Var = ((do1) S6).d0;
        } else {
            ql9Var = null;
        }
        if (ql9Var != null) {
            nl9Var = ql9Var.k(pl9Var);
        }
        if (nl9Var != null) {
            f3 = (nl9Var.A / 2.0f) + ql9Var.c + nl9Var.x;
            f2 = (nl9Var.z / 2.0f) + ql9Var.b + nl9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (pl9Var != null && pl9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        wx1Var.Eb(S6, (qh7) this.b, (bl9) this.c, view, f2, f3, pl9Var, false, z3, z2, false);
    }

    @Override
    public final boolean z() {
        return true;
    }

    public final void z0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.z0(int):void");
    }

    @Override
    public final void M() {
    }

    @Override
    public final void g0() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void A0(TLRPC.User user) {
    }

    @Override
    public final void s(Editable editable) {
    }

    @Override
    public final void x0(Object obj) {
    }

    private final void i0(long j, long j2, boolean z) {
    }

    public ma7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ma7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public ma7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ma7(CastDevice castDevice, x8g x8gVar) {
        this.a = (byte) 17;
        rjf.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = x8gVar;
    }

    public ma7(qac qacVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = qacVar;
    }

    public ma7(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new e53(executorService);
        this.c = new e53(executorService);
        Tasks.forResult(null);
        this.d = new e53(executorService2);
    }

    public ma7(uv6 uv6Var) {
        this.a = (byte) 4;
        this.b = uv6Var;
        this.c = w;
        this.d = new int[32];
    }

    public ma7(ef9 ef9Var) {
        this.a = (byte) 25;
        this.b = ef9Var;
        this.c = new nl2((byte) 0);
        this.d = new ArrayList();
    }

    public ma7(yl4 yl4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = yl4Var;
    }

    public ma7(l95 l95Var, r95 r95Var, r95 r95Var2, ozc ozcVar) {
        this.a = (byte) 19;
        tjf.h(r95Var != r95Var2, "Creating a self loop in the chain: %s", r95Var);
        this.b = r95Var;
        this.c = new rlc(l95Var, r95Var2, ozcVar);
        this.d = ozcVar;
    }

    public ma7(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public ma7(ta7 ta7Var) {
        this.a = (byte) 29;
        this.b = new f4b(0);
        this.c = new f4b(0);
        this.d = new WeakReference(ta7Var);
    }

    public ma7(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public ma7(byte[] bArr, bl6 bl6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = bl6Var;
    }

    public ma7(l67 l67Var, bl6 bl6Var) {
        this.a = (byte) 12;
        this.b = l67Var.k;
        this.c = l67Var.n;
        this.d = bl6Var;
    }

    public ma7(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma7.<init>(java.lang.String):void");
    }

    public ma7(ob5 ob5Var) {
        this.a = (byte) 6;
        this.b = ob5Var;
        this.c = Choreographer.getInstance();
        this.d = new pp(this, (byte) 0);
    }

    public ma7(e72 e72Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 22;
        this.c = e72Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public ma7(byte b) {
        this.a = b;
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
