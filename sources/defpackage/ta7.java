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
public class ta7 implements sn6, n42, erb, xo2, l95, m95, ul9, zp8 {
    public static int e;
    public static volatile ta7 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final i33 n = new i33((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final a53 s = new Object();
    public static final byte[] w = new byte[0];
    public static final nn6 x = new nn6(0, -9223372036854775807L);
    public static final nn6 y = new nn6(2, -9223372036854775807L);
    public static final nn6 H = new nn6(3, -9223372036854775807L);

    public ta7(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        ga7 ga7Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = h1c.b;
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
                    ga7Var = new ga7(context, str);
                    this.b = ga7Var;
                } else if (i3 >= 28) {
                    ga7Var = new ga7(context, str);
                    this.b = ga7Var;
                } else {
                    ga7Var = new ga7(context, str);
                    this.b = ga7Var;
                }
                ga7 ga7Var2 = ga7Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                q0(new fa7((byte) 1), new Handler(mainLooper));
                ga7Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new ti4(context, ga7Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            po6.j("tag must not be null or empty");
            throw null;
        }
        po6.j("context must not be null");
        throw null;
    }

    public static void B(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(ta7.class.getClassLoader());
        }
    }

    public static Bundle G0(Bundle bundle) {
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

    public static ta7 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new ta7(context);
                }
            }
        }
        return f;
    }

    public static int g0(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void h0(tl4 tl4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                tl4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void n0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void t() {
        if (!((Boolean) new z43(0, s, a53.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void w() {
        if (!((Boolean) new z43(0, s, a53.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public final Object A(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (v9h.b()) {
            try {
                v9h.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                y16 y16Var = (y16) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = y16Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            A(cls2, hashSet);
                        }
                    }
                }
                obj = y16Var.b((Context) this.d);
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

    public final void B0(pn6 pn6Var, mn6 mn6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        on6 on6Var = new on6(this, myLooper, pn6Var, mn6Var, i, SystemClock.elapsedRealtime());
        if (((on6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        i4h.q(z);
        this.c = on6Var;
        on6Var.b();
    }

    @Override
    public final synchronized void C() {
        ((wx6) this.c).C();
    }

    public final FileOutputStream C0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            n0(file2, (File) this.b);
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
            yz.b(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void D(lx2 lx2Var) {
        xk6 xk6Var;
        ab7 ab7Var = (ab7) ((WeakReference) this.d).get();
        if (ab7Var == null) {
            return;
        }
        L0();
        do {
            kx2 kx2Var = (kx2) lx2Var.c.poll();
            if (kx2Var == null) {
                lx2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            L(lx2Var.a);
            atomicReference.set(kx2Var.run());
            xk6Var = (xk6) atomicReference.get();
        } while (xk6Var.isDone());
        xk6Var.b(new dr1(this, ab7Var, lx2Var, (byte) 25), cv3.a);
    }

    public final void D0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            kc5 kc5Var = (kc5) this.b;
            pp9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) kc5Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = sne.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    public final void E(final z97 z97Var) {
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).get(z97Var);
        if (lx2Var != null) {
            final vw8 vw8Var = lx2Var.g;
            lx2Var.g = vw8.b;
            lx2Var.c.add(new kx2(z97Var, vw8Var) {
                public final z97 b;

                @Override
                public final xk6 run() {
                    ab7 ab7Var = (ab7) ((WeakReference) ta7.this.d).get();
                    if (ab7Var != null) {
                        ab7Var.n(this.b);
                    }
                    return i06.b;
                }
            });
            if (lx2Var.f) {
                return;
            }
            lx2Var.f = true;
            D(lx2Var);
        }
    }

    public final java.lang.Object F(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.F(android.graphics.Bitmap):java.lang.Object");
    }

    @Override
    public final boolean F0() {
        return false;
    }

    public jm0 G() {
        int[] iArr;
        qv6 qv6Var = (qv6) this.b;
        int i = qv6Var.a;
        int i2 = qv6Var.b;
        jm0 jm0Var = new jm0(i, i2);
        if (((byte[]) this.c).length < i) {
            this.c = new byte[i];
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            iArr = (int[]) this.d;
            if (i4 >= 32) {
                break;
            }
            iArr[i4] = 0;
            i4++;
        }
        for (int i5 = 1; i5 < 5; i5++) {
            byte[] b = qv6Var.b((i2 * i5) / 5, (byte[]) this.c);
            int i6 = (i << 2) / 5;
            for (int i7 = i / 5; i7 < i6; i7++) {
                int i8 = (b[i7] & 255) >> 3;
                iArr[i8] = iArr[i8] + 1;
            }
        }
        int length = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i13 > i9) {
                i11 = i12;
                i9 = i13;
            }
            if (i13 > i10) {
                i10 = i13;
            }
        }
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < length; i16++) {
            int i17 = i16 - i11;
            int i18 = iArr[i16] * i17 * i17;
            if (i18 > i15) {
                i14 = i16;
                i15 = i18;
            }
        }
        if (i11 <= i14) {
            int i19 = i11;
            i11 = i14;
            i14 = i19;
        }
        if (i11 - i14 > length / 16) {
            int i20 = i11 - 1;
            int i21 = -1;
            int i22 = i20;
            while (i20 > i14) {
                int i23 = i20 - i14;
                int i24 = (i10 - iArr[i20]) * (i11 - i20) * i23 * i23;
                if (i24 > i21) {
                    i22 = i20;
                    i21 = i24;
                }
                i20--;
            }
            int i25 = i22 << 3;
            byte[] a = qv6Var.a();
            int[] iArr2 = jm0Var.d;
            int i26 = jm0Var.c;
            int i27 = i >>> 5;
            int i28 = i & 31;
            int i29 = 0;
            while (i29 < i2) {
                int i30 = i29 * i;
                int i31 = i29 * i26;
                int i32 = i3;
                while (i32 < i27) {
                    iArr2[i31 + i32] = g0(i30, i25, a) | (g0(i30 + 8, i25, a) << 8) | (g0(i30 + 16, i25, a) << 16) | (g0(i30 + 24, i25, a) << 24);
                    i32++;
                    i30 += 32;
                }
                if (i28 != 0) {
                    int i33 = 0;
                    for (int i34 = 0; i34 < i28; i34++) {
                        i33 |= (((a[i30 + i34] & 255) - i25) >>> 31) << i34;
                    }
                    iArr2[i31 + i27] = i33;
                }
                i29++;
                i3 = 0;
            }
            return jm0Var;
        }
        throw m28.a();
    }

    public final View H(int i) {
        return ((RecyclerView) ((kc5) this.b).b).getChildAt(R(i));
    }

    @Override
    public final synchronized void H0(o95 o95Var, long j) {
        ((wx6) this.c).v(o95Var, j);
    }

    @Override
    public final boolean I() {
        return false;
    }

    public final void I0(boolean z, float f2) {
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

    public final int J() {
        return ((RecyclerView) ((kc5) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        kvb kvbVar;
        String str = (String) this.c;
        cu0 cu0Var = (cu0) this.d;
        long j3 = cu0Var.d;
        t42 t42Var = (t42) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = t42Var.s1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof t17) {
                    urb l = urb.l((t17) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    lvb D = lvb.D(cu0Var.a.getParentActivity(), cu0Var.b);
                    RectF rectF = D.L;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (kq7.w1(i5).B2()) {
                            i5.b(i5);
                        } else {
                            D.z0 = j3;
                            D.A0 = str;
                            D.y0 = false;
                            D.e = false;
                            D.G2 = false;
                            if (windowManager != null && (kvbVar = D.n) != null && kvbVar.getParent() == null) {
                                an.x3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.O1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.S1 = l.K ? 1 : 0;
                            D.w0.g = false;
                            D.N = false;
                            Point point = an.q;
                            rectF.set(0.0f, an.M(100.0f), point.x, an.M(100.0f) + point.y);
                            D.K = an.M(8.0f);
                            D.r.c();
                            zub zubVar = D.l0;
                            boolean z5 = D.N;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            zubVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.O = 0.0f;
                            an.i2(D.b);
                            urb urbVar = D.O1;
                            if (urbVar != null) {
                                D.g1.setText(urbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.f1.b(false, false);
                            D.f1.b(true, true);
                            D.e(1.0f, true, new utb(D, (byte) 26));
                            D.b();
                        }
                    }
                    an.i3(new pt0(t42Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final t06 K() {
        L0();
        return t06.q(((pu) this.b).values());
    }

    @Override
    public final boolean K0() {
        return true;
    }

    public final z97 L(Object obj) {
        L0();
        return (z97) ((pu) this.b).get(obj);
    }

    public final void L0() {
        boolean z;
        ab7 ab7Var = (ab7) ((WeakReference) this.d).get();
        if (ab7Var != null) {
            if (Looper.myLooper() == ab7Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
        }
    }

    @Override
    public final void M(o95 o95Var) {
        ((fke) this.d).f(new eh1(this, o95Var, (byte) 0), true);
    }

    @Override
    public final synchronized void N0() {
        ((wx6) this.c).N0();
        n95 n95Var = (n95) this.b;
        Objects.requireNonNull(n95Var);
        ((fke) this.d).f(new fh1(n95Var, (byte) 0), true);
    }

    public final long O() {
        pg3 pg3Var = (pg3) this.d;
        if (pg3Var != null) {
            return pg3Var.d;
        }
        return -1L;
    }

    @Override
    public final void Q() {
        ((z62) this.c).i0.D();
    }

    public final int R(int i) {
        gl2 gl2Var = (gl2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((kc5) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int z = i - (i2 - gl2Var.z(i2));
                if (z == 0) {
                    while (gl2Var.F(i2)) {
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

    @Override
    public final boolean S() {
        return false;
    }

    public final m11 T(z97 z97Var) {
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).get(z97Var);
        if (lx2Var != null) {
            return lx2Var.b;
        }
        return null;
    }

    @Override
    public final void U(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            z62 z62Var = (z62) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            t42 t42Var = z62Var.d;
            if (!hashMap.isEmpty() && z62Var.i0 != null && !z62Var.c0) {
                z62Var.c0 = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof t17) {
                        t17 t17Var = (t17) obj;
                        String str2 = t17Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = t17Var.I;
                        }
                        obj2.e = t17Var.c;
                        obj2.f = t17Var.g;
                        obj2.k = t17Var.s;
                        obj2.o = t17Var.b;
                        CharSequence charSequence = t17Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = t17Var.n;
                        obj2.j = t17Var.r;
                        obj2.h = t17Var.x;
                    }
                }
                dl.X(t42Var.Q2, t42Var.k0(), arrayList2.size() + t42Var.f0(), new l62(z62Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final View V(int i) {
        return ((RecyclerView) ((kc5) this.b).b).getChildAt(i);
    }

    public final int W() {
        return ((RecyclerView) ((kc5) this.b).b).getChildCount();
    }

    public final boolean X() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void Y(View view) {
        ((ArrayList) this.d).add(view);
        kc5 kc5Var = (kc5) this.b;
        pp9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) kc5Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = sne.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = sne.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void Z(defpackage.wb3 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.qd9 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.Z(wb3, android.net.Uri, java.util.Map, long, long, qd9):void");
    }

    @Override
    public final rf3 a(cx4 cx4Var, LogSessionId logSessionId) {
        rf3 a = ((lg3) this.b).a(cx4Var, logSessionId);
        this.c = a.c();
        return a;
    }

    public final boolean a0(z97 z97Var) {
        L0();
        if (((pu) this.c).get(z97Var) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            on6 on6Var = (on6) this.c;
            if (on6Var != null) {
                int i = on6Var.a;
                IOException iOException2 = on6Var.e;
                if (iOException2 != null && on6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final boolean b0() {
        if (((on6) this.c) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        return ((lg3) this.b).c();
    }

    public final boolean c0(z97 z97Var, int i) {
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).get(z97Var);
        ab7 ab7Var = (ab7) ((WeakReference) this.d).get();
        if (lx2Var != null && lx2Var.e.a(i) && ab7Var != null) {
            ab7Var.t();
            if (ab7Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    public final boolean d0(z97 z97Var, int i) {
        boolean z;
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).get(z97Var);
        if (lx2Var != null) {
            wra wraVar = lx2Var.d;
            wraVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.e("Use contains(Command) for custom command", z);
            for (vra vraVar : wraVar.a) {
                if (vraVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final rf3 e(cx4 cx4Var, LogSessionId logSessionId) {
        rf3 e2 = ((lg3) this.b).e(cx4Var, logSessionId);
        this.d = e2.c();
        return e2;
    }

    public final boolean e0(z97 z97Var, vra vraVar) {
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).get(z97Var);
        if (lx2Var != null) {
            f16 f16Var = lx2Var.d.a;
            vraVar.getClass();
            if (f16Var.contains(vraVar) || mr2.i(vraVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(Object obj, z97 z97Var, wra wraVar, vw8 vw8Var) {
        pu puVar = (pu) this.c;
        L0();
        z97 L = L(obj);
        if (L == null) {
            ((pu) this.b).put(obj, z97Var);
            awd awdVar = awd.a;
            g6e g6eVar = g6e.b;
            ab7 ab7Var = (ab7) ((WeakReference) this.d).get();
            if (ab7Var != null) {
                ab7Var.t();
                kx8 kx8Var = ab7Var.t;
                awdVar = kx8Var.T0();
                if (kx8Var.m0(30)) {
                    g6eVar = kx8Var.f0();
                }
            }
            puVar.put(z97Var, new lx2(obj, new m11((byte) 3), wraVar, vw8Var, awdVar, g6eVar));
            return;
        }
        lx2 lx2Var = (lx2) puVar.get(L);
        lx2Var.getClass();
        lx2Var.d = wraVar;
        lx2Var.e = vw8Var;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final synchronized void h() {
        ((wx6) this.c).x();
    }

    public final void i(z97 z97Var, int i, kx2 kx2Var) {
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).get(z97Var);
        if (lx2Var != null) {
            vw8 vw8Var = lx2Var.g;
            vw8Var.getClass();
            uw8 uw8Var = new uw8(vw8Var);
            uw8Var.a.b(i);
            lx2Var.g = uw8Var.b();
            lx2Var.c.add(kx2Var);
        }
    }

    public final void i0(qn6 qn6Var) {
        br9 br9Var = (br9) this.b;
        on6 on6Var = (on6) this.c;
        if (on6Var != null) {
            on6Var.a(true);
        }
        if (qn6Var != null) {
            br9Var.execute(new u04(qn6Var, (byte) 24));
        }
        ye5 ye5Var = br9Var.b;
        br9Var.a.shutdown();
    }

    public final void j(xl2 xl2Var) {
        if (((ul2) this.b) == null) {
            this.b = new ul2();
        }
        for (int i = 0; i < xl2Var.a.size(); i++) {
            ul2 ul2Var = (ul2) this.b;
            wl2 a = xl2Var.a(i);
            ul2Var.h.put(a.d, a);
            ul2Var.g();
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((gl2) this.c).J();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((kc5) this.b).b;
            if (size < 0) {
                break;
            }
            pp9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = sne.a;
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

    @Override
    public final void k(ArrayList arrayList) {
        switch (this.a) {
            case 14:
                jf1 jf1Var = (jf1) this.c;
                if (jf1Var.getParent() == null) {
                    ((ef1) this.d).b.u();
                    return;
                } else {
                    jf1Var.setSegments(arrayList);
                    return;
                }
            default:
                mb2 mb2Var = (mb2) this.b;
                View view = mb2Var.a;
                if (mb2Var.c == ((jrb[]) this.c)[0]) {
                    mb2Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void k0(z97 z97Var) {
        ArrayList arrayList;
        L0();
        lx2 lx2Var = (lx2) ((pu) this.c).remove(z97Var);
        if (lx2Var != null) {
            ((pu) this.b).remove(lx2Var.a);
            m11 m11Var = lx2Var.b;
            synchronized (m11Var.c) {
                m11Var.b = true;
                arrayList = new ArrayList(((pu) m11Var.d).values());
                ((pu) m11Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((sqa) obj).o();
            }
            ab7 ab7Var = (ab7) ((WeakReference) this.d).get();
            if (ab7Var != null && !ab7Var.i()) {
                ghe.c0(ab7Var.l, new ix2(ab7Var, z97Var, (byte) 0));
            }
        }
    }

    public final void l(int i, View view, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((kc5) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((gl2) this.c).G(R, z);
        if (z) {
            Y(view);
        }
        recyclerView.addView(view, R);
        pp9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        to9 to9Var = recyclerView.x;
        if (to9Var != null && X != null) {
            to9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((cp9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void l0(xl2 xl2Var) {
        if (((ul2) this.b) != null) {
            for (int i = 0; i < xl2Var.a.size(); i++) {
                ul2 ul2Var = (ul2) this.b;
                ul2Var.h.remove(xl2Var.a(i).d);
                ul2Var.g();
            }
        }
    }

    public final void m(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((kc5) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((gl2) this.c).G(R, z);
        if (z) {
            Y(view);
        }
        pp9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, R, layoutParams);
    }

    @Override
    public final void n(long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                ((ff1) this.b).h(j, j2, z);
                return;
            default:
                return;
        }
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        km9 km9Var;
        float f2;
        float f3;
        boolean z3;
        rx1 rx1Var = (rx1) this.d;
        ai0 U6 = rx1Var.U6(((vh7) this.b).i1(), true);
        hm9 hm9Var = null;
        if (U6 instanceof wf2) {
            km9Var = ((wf2) U6).R;
        } else if (U6 instanceof zn1) {
            km9Var = ((zn1) U6).d0;
        } else {
            km9Var = null;
        }
        if (km9Var != null) {
            hm9Var = km9Var.k(jm9Var);
        }
        if (hm9Var != null) {
            f3 = (hm9Var.A / 2.0f) + km9Var.c + hm9Var.x;
            f2 = (hm9Var.z / 2.0f) + km9Var.b + hm9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (jm9Var != null && jm9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        rx1Var.Hb(U6, (vh7) this.b, (vl9) this.c, view, f2, f3, jm9Var, false, z3, z2, false);
    }

    public final void o0(boolean z) {
        ((ga7) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw qz6.k(it);
    }

    @Override
    public final void p() {
        switch (this.a) {
            case 14:
                ef1 ef1Var = (ef1) this.d;
                df1 df1Var = ef1Var.a;
                ff1 ff1Var = ef1Var.c;
                if (ff1Var != null) {
                    ff1Var.e();
                    ef1Var.c = null;
                }
                jf1 jf1Var = (jf1) this.c;
                if (jf1Var.getParent() != null) {
                    df1Var.K0(jf1Var);
                }
                new x51(df1Var.A(), df1Var.B()).Q(2131624012, 36, qo6.M0(2131744159, null)).k(true);
                return;
            default:
                if (((mb2) this.b).c == ((jrb[]) this.c)[0]) {
                    nb2.e((View) this.d);
                    return;
                }
                return;
        }
    }

    public final void p0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            yaf.i("Null backendName");
        }
    }

    public final ld0 q() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((q39) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new ld0((String) this.b, (byte[]) this.c, (q39) this.d);
        }
        dld.b("Missing required properties:".concat(str));
        return null;
    }

    public final void q0(fa7 fa7Var, Handler handler) {
        ga7 ga7Var = (ga7) this.b;
        if (fa7Var == null) {
            ga7Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        ga7Var.d(fa7Var, handler);
    }

    public final void r() {
        on6 on6Var = (on6) this.c;
        on6Var.getClass();
        on6Var.a(false);
    }

    public final void r0(rl2 rl2Var) {
        xl2 xl2Var;
        xl2 xl2Var2 = (xl2) this.c;
        if (xl2Var2 != null && ((rl2) this.d) == null && rl2Var != null) {
            j(xl2Var2);
        }
        if (((rl2) this.d) != null && (xl2Var = (xl2) this.c) != null && rl2Var == null) {
            l0(xl2Var);
        }
        rl2 rl2Var2 = (rl2) this.d;
        if (rl2Var2 != null) {
            fr9 fr9Var = rl2Var2.a;
            g4h.e("Must be called from the main thread.");
            fr9Var.i.remove(rl2Var2);
        }
        if (rl2Var != null) {
            rl2Var.a.p(rl2Var);
            xl2 xl2Var3 = (xl2) this.c;
            if (xl2Var3 != null) {
                rl2Var.d = xl2Var3;
                rl2Var.g = 0;
                rl2Var.h = 0;
                rl2Var.p();
            }
        }
        this.d = rl2Var;
    }

    @Override
    public final void s(o1 o1Var) {
        o1Var.run();
    }

    public final void t0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        ga7 ga7Var = (ga7) this.b;
        ga7Var.h = mediaMetadataCompat;
        MediaSession mediaSession = ga7Var.a;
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
            case 25:
                return ((gl2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void u0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override
    public final boolean v() {
        return true;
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
                        Log.e("MediaSessionCompat", qz6.m(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    po6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        ga7 ga7Var = (ga7) this.b;
        MediaSession mediaSession = ga7Var.a;
        ga7Var.g = arrayList;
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
                queueItem = pa7.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.w0(int):void");
    }

    public final void y(int i) {
        pp9 X;
        int R = R(i);
        ((gl2) this.c).H(R);
        RecyclerView recyclerView = (RecyclerView) ((kc5) this.b).b;
        View childAt = recyclerView.getChildAt(R);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, R);
    }

    public final void y0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.y0(int):void");
    }

    public final void z(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (y16.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    A((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    @Override
    public final void N() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void x(Editable editable) {
    }

    @Override
    public final void z0(Object obj) {
    }

    private final void f0(long j, long j2, boolean z) {
    }

    public ta7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ta7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public ta7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ta7(CastDevice castDevice, nth nthVar) {
        this.a = (byte) 17;
        g4h.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = nthVar;
    }

    public ta7(zwd zwdVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = zwdVar;
    }

    public ta7(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new y43(executorService);
        this.c = new y43(executorService);
        Tasks.forResult(null);
        this.d = new y43(executorService2);
    }

    public ta7(qv6 qv6Var) {
        this.a = (byte) 4;
        this.b = qv6Var;
        this.c = w;
        this.d = new int[32];
    }

    public ta7(kc5 kc5Var) {
        this.a = (byte) 25;
        this.b = kc5Var;
        this.c = new gl2((byte) 0);
        this.d = new ArrayList();
    }

    public ta7(tl4 tl4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = tl4Var;
    }

    public ta7(h95 h95Var, n95 n95Var, n95 n95Var2, fke fkeVar) {
        this.a = (byte) 19;
        i4h.h(n95Var != n95Var2, "Creating a self loop in the chain: %s", n95Var);
        this.b = n95Var;
        this.c = new wx6(h95Var, n95Var2, fkeVar);
        this.d = fkeVar;
    }

    public ta7(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public ta7(ab7 ab7Var) {
        this.a = (byte) 29;
        this.b = new x4b(0);
        this.c = new x4b(0);
        this.d = new WeakReference(ab7Var);
    }

    public ta7(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public ta7(byte[] bArr, xk6 xk6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = xk6Var;
    }

    public ta7(t67 t67Var, xk6 xk6Var) {
        this.a = (byte) 12;
        this.b = t67Var.k;
        this.c = t67Var.n;
        this.d = xk6Var;
    }

    public ta7(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ta7.<init>(java.lang.String):void");
    }

    public ta7(kb5 kb5Var) {
        this.a = (byte) 6;
        this.b = kb5Var;
        this.c = Choreographer.getInstance();
        this.d = new np(this, (byte) 0);
    }

    public ta7(z62 z62Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 22;
        this.c = z62Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public ta7(byte b) {
        this.a = b;
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
