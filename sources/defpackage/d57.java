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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class d57 implements qh6, q22, ohb, jm2, k55, l55, me9, bk7, ij8 {
    public static int e;
    public static volatile d57 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final p03 n = new p03((byte) 0);
    public static final ua r = new ua((byte) 29);
    public static final g23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final lh6 x = new lh6(0, -9223372036854775807L);
    public static final lh6 y = new lh6(2, -9223372036854775807L);
    public static final lh6 H = new lh6(3, -9223372036854775807L);

    public d57(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        q47 q47Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = qrb.b;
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
                    q47Var = new q47(context, str);
                    this.b = q47Var;
                } else if (i3 >= 28) {
                    q47Var = new q47(context, str);
                    this.b = q47Var;
                } else {
                    q47Var = new q47(context, str);
                    this.b = q47Var;
                }
                q47 q47Var2 = q47Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                h0(new p47((byte) 1), new Handler(mainLooper));
                q47Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new kf4(context, q47Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            ej6.j("tag must not be null or empty");
            throw null;
        }
        ej6.j("context must not be null");
        throw null;
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(d57.class.getClassLoader());
        }
    }

    public static d57 M(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new d57(context);
                }
            }
        }
        return f;
    }

    public static int W(int i, int i2, byte[] bArr) {
        return (((bArr[i] & 255) - i2) >>> 31) | ((((bArr[i + 1] & 255) - i2) >>> 31) << 1) | ((((bArr[i + 2] & 255) - i2) >>> 31) << 2) | ((((bArr[i + 3] & 255) - i2) >>> 31) << 3) | ((((bArr[i + 4] & 255) - i2) >>> 31) << 4) | ((((bArr[i + 5] & 255) - i2) >>> 31) << 5) | ((((bArr[i + 6] & 255) - i2) >>> 31) << 6) | ((((bArr[i + 7] & 255) - i2) >>> 31) << 7);
    }

    public static void X(bi4 bi4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                bi4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void e0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static Bundle t0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        D(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static final void w() {
        if (!((Boolean) new f23(0, s, g23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void x() {
        if (!((Boolean) new f23(0, s, g23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public final Object A(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (j4i.b()) {
            try {
                j4i.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                kw5 kw5Var = (kw5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = kw5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            A(cls2, hashSet);
                        }
                    }
                }
                obj = kw5Var.b((Context) this.d);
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
    public final void B(View view, af9 af9Var, boolean z, boolean z2) {
        bf9 bf9Var;
        float f2;
        float f3;
        boolean z3;
        yv1 yv1Var = (yv1) this.d;
        hh0 U6 = yv1Var.U6(((dc7) this.b).j1(), true);
        ye9 ye9Var = null;
        if (U6 instanceof pd2) {
            bf9Var = ((pd2) U6).R;
        } else if (U6 instanceof pm1) {
            bf9Var = ((pm1) U6).d0;
        } else {
            bf9Var = null;
        }
        if (bf9Var != null) {
            ye9Var = bf9Var.k(af9Var);
        }
        if (ye9Var != null) {
            f3 = (ye9Var.A / 2.0f) + bf9Var.c + ye9Var.x;
            f2 = (ye9Var.z / 2.0f) + bf9Var.b + ye9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (af9Var != null && af9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        yv1Var.Hb(U6, (dc7) this.b, (ne9) this.c, view, f2, f3, af9Var, false, z3, z2, false);
    }

    @Override
    public final synchronized void C() {
        ((fs6) this.c).C();
    }

    public final java.lang.Object E(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.E(android.graphics.Bitmap):java.lang.Object");
    }

    public ol0 F() {
        int[] iArr;
        dq6 dq6Var = (dq6) this.b;
        int i = dq6Var.a;
        int i2 = dq6Var.b;
        ol0 ol0Var = new ol0(i, i2);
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
            byte[] b = dq6Var.b((i2 * i5) / 5, (byte[]) this.c);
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
            byte[] a = dq6Var.a();
            int[] iArr2 = ol0Var.d;
            int i26 = ol0Var.c;
            int i27 = i >>> 5;
            int i28 = i & 31;
            int i29 = 0;
            while (i29 < i2) {
                int i30 = i29 * i;
                int i31 = i29 * i26;
                int i32 = i3;
                while (i32 < i27) {
                    iArr2[i31 + i32] = W(i30, i25, a) | (W(i30 + 8, i25, a) << 8) | (W(i30 + 16, i25, a) << 16) | (W(i30 + 24, i25, a) << 24);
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
            return ol0Var;
        }
        throw nw7.a();
    }

    @Override
    public final synchronized void F0() {
        ((fs6) this.c).F0();
        m55 m55Var = (m55) this.b;
        Objects.requireNonNull(m55Var);
        ((mef) this.d).f(new xf1(m55Var, (byte) 0), true);
    }

    public final View G(int i) {
        return ((RecyclerView) ((xa8) this.b).b).getChildAt(N(i));
    }

    public final int H() {
        return ((RecyclerView) ((xa8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    @Override
    public final void I(n55 n55Var) {
        ((mef) this.d).f(new wf1(this, n55Var, (byte) 0), true);
    }

    @Override
    public final boolean J() {
        return true;
    }

    public final long K() {
        td3 td3Var = (td3) this.d;
        if (td3Var != null) {
            return td3Var.d;
        }
        return -1L;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean L1() {
        return true;
    }

    public final int N(int i) {
        ui2 ui2Var = (ui2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((xa8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int A = i - (i2 - ui2Var.A(i2));
                if (A == 0) {
                    while (ui2Var.G(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += A;
            }
            return -1;
        }
        return -1;
    }

    public final View O(int i) {
        return ((RecyclerView) ((xa8) this.b).b).getChildAt(i);
    }

    public final int P() {
        return ((RecyclerView) ((xa8) this.b).b).getChildCount();
    }

    public final boolean Q() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void R(View view) {
        ((ArrayList) this.d).add(view);
        xa8 xa8Var = (xa8) this.b;
        ci9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) xa8Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = cif.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.O0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = cif.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void S(defpackage.a93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.l69 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.S(a93, android.net.Uri, java.util.Map, long, long, l69):void");
    }

    public final boolean T() {
        if (((mh6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void Y(oh6 oh6Var) {
        oj9 oj9Var = (oj9) this.b;
        mh6 mh6Var = (mh6) this.c;
        if (mh6Var != null) {
            mh6Var.a(true);
        }
        if (oh6Var != null) {
            oj9Var.execute(new ru3(oh6Var, (byte) 27));
        }
        wa5 wa5Var = oj9Var.b;
        oj9Var.a.shutdown();
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a() {
        ((nr1) this.b).c(false);
        ((kv1) this.d).a.presentFragment((yv1) this.c);
    }

    @Override
    public final vc3 b(et4 et4Var, LogSessionId logSessionId) {
        vc3 b = ((pd3) this.b).b(et4Var, logSessionId);
        this.c = b.c();
        return b;
    }

    @Override
    public final boolean c() {
        return ((pd3) this.b).c();
    }

    public final void c0() {
        RecyclerView recyclerView;
        int i;
        ((ui2) this.c).J();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((xa8) this.b).b;
            if (size < 0) {
                break;
            }
            ci9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.O0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = cif.a;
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
    public final boolean d() {
        return true;
    }

    public final void d0(lj2 lj2Var) {
        if (((ij2) this.b) != null) {
            for (int i = 0; i < lj2Var.a.size(); i++) {
                ij2 ij2Var = (ij2) this.b;
                ij2Var.h.remove(lj2Var.b(i).d);
                ij2Var.g();
            }
        }
    }

    @Override
    public final void e() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            mh6 mh6Var = (mh6) this.c;
            if (mh6Var != null) {
                int i = mh6Var.a;
                IOException iOException2 = mh6Var.e;
                if (iOException2 != null && mh6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(boolean z) {
        ((q47) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw zt6.l(it);
    }

    public final void g0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            i3g.j("Null backendName");
        }
    }

    public final void h0(p47 p47Var, Handler handler) {
        q47 q47Var = (q47) this.b;
        if (p47Var == null) {
            q47Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        q47Var.d(p47Var, handler);
    }

    @Override
    public final vc3 i(et4 et4Var, LogSessionId logSessionId) {
        vc3 i = ((pd3) this.b).i(et4Var, logSessionId);
        this.d = i.c();
        return i;
    }

    public final void i0(fj2 fj2Var) {
        lj2 lj2Var;
        lj2 lj2Var2 = (lj2) this.c;
        if (lj2Var2 != null && ((fj2) this.d) == null && fj2Var != null) {
            l(lj2Var2);
        }
        if (((fj2) this.d) != null && (lj2Var = (lj2) this.c) != null && fj2Var == null) {
            d0(lj2Var);
        }
        fj2 fj2Var2 = (fj2) this.d;
        if (fj2Var2 != null) {
            sj9 sj9Var = fj2Var2.a;
            ryh.e("Must be called from the main thread.");
            sj9Var.i.remove(fj2Var2);
        }
        if (fj2Var != null) {
            fj2Var.a.p(fj2Var);
            lj2 lj2Var3 = (lj2) this.c;
            if (lj2Var3 != null) {
                fj2Var.d = lj2Var3;
                fj2Var.g = 0;
                fj2Var.h = 0;
                fj2Var.p();
            }
        }
        this.d = fj2Var;
    }

    @Override
    public final void j() {
        ((c52) this.c).i0.E();
    }

    public final void j0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        q47 q47Var = (q47) this.b;
        q47Var.h = mediaMetadataCompat;
        MediaSession mediaSession = q47Var.a;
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

    @Override
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    public final void k0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.k0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void l(lj2 lj2Var) {
        if (((ij2) this.b) == null) {
            this.b = new ij2();
        }
        for (int i = 0; i < lj2Var.a.size(); i++) {
            ij2 ij2Var = (ij2) this.b;
            kj2 b = lj2Var.b(i);
            ij2Var.h.put(b.d, b);
            ij2Var.g();
        }
    }

    public final void l0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", zt6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    ej6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        q47 q47Var = (q47) this.b;
        MediaSession mediaSession = q47Var.a;
        q47Var.g = arrayList;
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
                queueItem = z47.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    @Override
    public final synchronized void l1(n55 n55Var, long j) {
        ((fs6) this.c).w(n55Var, j);
    }

    public final void m(int i, View view, boolean z) {
        int N;
        RecyclerView recyclerView = (RecyclerView) ((xa8) this.b).b;
        if (i < 0) {
            N = recyclerView.getChildCount();
        } else {
            N = N(i);
        }
        ((ui2) this.c).H(N, z);
        if (z) {
            R(view);
        }
        recyclerView.addView(view, N);
        ci9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        gh9 gh9Var = recyclerView.x;
        if (gh9Var != null && X != null) {
            gh9Var.y(X);
        }
        ArrayList arrayList = recyclerView.T;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ph9) recyclerView.T.get(size)).c(view);
            }
        }
    }

    public final void m0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.m0(int):void");
    }

    @Override
    public final void n(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            c52 c52Var = (c52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            w22 w22Var = c52Var.d;
            if (!hashMap.isEmpty() && c52Var.i0 != null && !c52Var.c0) {
                c52Var.c0 = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof bw6) {
                        bw6 bw6Var = (bw6) obj;
                        String str2 = bw6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = bw6Var.I;
                        }
                        obj2.e = bw6Var.c;
                        obj2.f = bw6Var.g;
                        obj2.k = bw6Var.s;
                        obj2.o = bw6Var.b;
                        CharSequence charSequence = bw6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = bw6Var.n;
                        obj2.j = bw6Var.r;
                        obj2.h = bw6Var.x;
                    }
                }
                qk.X(w22Var.Q2, w22Var.k0(), arrayList2.size() + w22Var.f0(), new o42(c52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final void o(ArrayList arrayList) {
        switch (this.a) {
            case 15:
                be1 be1Var = (be1) this.c;
                if (be1Var.getParent() == null) {
                    ((wd1) this.d).b.A();
                    return;
                } else {
                    be1Var.setSegments(arrayList);
                    return;
                }
            default:
                m92 m92Var = (m92) this.b;
                View view = m92Var.a;
                if (m92Var.c == ((uhb[]) this.c)[0]) {
                    m92Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void p(long j, long j2, boolean z) {
        switch (this.a) {
            case 15:
                ((xd1) this.b).f(j, j2, z);
                return;
            default:
                return;
        }
    }

    public final void p0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.p0(int):void");
    }

    public final void q(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int N;
        RecyclerView recyclerView = (RecyclerView) ((xa8) this.b).b;
        if (i < 0) {
            N = recyclerView.getChildCount();
        } else {
            N = N(i);
        }
        ((ui2) this.c).H(N, z);
        if (z) {
            R(view);
        }
        ci9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, N, layoutParams);
    }

    public final void q0(nh6 nh6Var, kh6 kh6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        mh6 mh6Var = new mh6(this, myLooper, nh6Var, kh6Var, i, SystemClock.elapsedRealtime());
        if (((mh6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        this.c = mh6Var;
        mh6Var.b();
    }

    @Override
    public final void r(boolean z) {
        ((nr1) this.b).c(false);
        ((kv1) this.d).a.presentFragment((yv1) this.c);
    }

    public final FileOutputStream r0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            e0(file2, (File) this.b);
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
            jz.f(file, "Failed to create directory for ");
            return null;
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        qlb qlbVar;
        String str = (String) this.c;
        ft0 ft0Var = (ft0) this.d;
        long j3 = ft0Var.d;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof bw6) {
                    fib l = fib.l((bw6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    rlb D = rlb.D(ft0Var.a.getParentActivity(), ft0Var.b);
                    RectF rectF = D.L;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (mk7.w1(i5).B2()) {
                            csg.b(i5);
                        } else {
                            D.z0 = j3;
                            D.A0 = str;
                            D.y0 = false;
                            D.e = false;
                            D.G2 = false;
                            if (windowManager != null && (qlbVar = D.n) != null && qlbVar.getParent() == null) {
                                nm.x3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.O1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.S1 = l.K ? 1 : 0;
                            D.w0.g = false;
                            D.N = false;
                            Point point = nm.q;
                            rectF.set(0.0f, nm.M(100.0f), point.x, nm.M(100.0f) + point.y);
                            D.K = nm.M(8.0f);
                            D.r.c();
                            flb flbVar = D.l0;
                            boolean z5 = D.N;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            flbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.O = 0.0f;
                            nm.i2(D.b);
                            fib fibVar = D.O1;
                            if (fibVar != null) {
                                D.g1.setText(fibVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.f1.b(false, false);
                            D.f1.b(true, true);
                            D.e(1.0f, true, new bkb(D, (byte) 27));
                            D.b();
                        }
                    }
                    nm.i3(new rs0(w22Var, (byte) 0), 400L);
                }
            }
        }
    }

    @Override
    public final synchronized void s() {
        ((fs6) this.c).y();
    }

    public final void s0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            xa8 xa8Var = (xa8) this.b;
            ci9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) xa8Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.O0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = cif.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    @Override
    public final void t() {
        switch (this.a) {
            case 15:
                wd1 wd1Var = (wd1) this.d;
                vd1 vd1Var = wd1Var.a;
                xd1 xd1Var = wd1Var.c;
                if (xd1Var != null) {
                    xd1Var.b();
                    wd1Var.c = null;
                }
                be1 be1Var = (be1) this.c;
                if (be1Var.getParent() != null) {
                    vd1Var.M0(be1Var);
                }
                new v41(vd1Var.o(), vd1Var.x()).Q(2131624012, 36, fj6.M0(2131744125, null)).k(true);
                return;
            default:
                if (((m92) this.b).c == ((uhb[]) this.c)[0]) {
                    n92.g((View) this.d);
                    return;
                }
                return;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 27:
                return ((ui2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final vc0 u() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((ww8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new vc0((String) this.b, (byte[]) this.c, (ww8) this.d);
        }
        rfe.b("Missing required properties:".concat(str));
        return null;
    }

    public final void u0(boolean z, float f2) {
        a8[] a8VarArr = (a8[]) this.d;
        for (int i = 0; i < a8VarArr.length; i++) {
            if (z && ((i == 0 && Math.abs(f2 - 0.2f) < 0.01f) || ((i == 1 && Math.abs(f2 - 0.5f) < 0.1f) || ((i == 2 && Math.abs(f2 - 1.0f) < 0.1f) || ((i == 3 && Math.abs(f2 - 1.5f) < 0.1f) || (i == 4 && Math.abs(f2 - 2.0f) < 0.1f)))))) {
                a8VarArr[i].d(-9718023, -9718023);
            } else {
                a8VarArr[i].d(-328966, -328966);
            }
        }
        ((v7) this.c).e(true, f2);
    }

    public final void v() {
        mh6 mh6Var = (mh6) this.c;
        mh6Var.getClass();
        mh6Var.a(false);
    }

    public final void y(int i) {
        ci9 X;
        int N = N(i);
        ((ui2) this.c).I(N);
        RecyclerView recyclerView = (RecyclerView) ((xa8) this.b).b;
        View childAt = recyclerView.getChildAt(N);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, N);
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
                        if (kw5.class.isAssignableFrom(cls)) {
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
    public final void B0() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void K0(Object obj) {
    }

    @Override
    public final void V(k2d k2dVar) {
    }

    @Override
    public final void h(Editable editable) {
    }

    private final void U(long j, long j2, boolean z) {
    }

    public d57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public d57(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public d57(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public d57(CastDevice castDevice, oni oniVar) {
        this.a = (byte) 18;
        ryh.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = oniVar;
    }

    public d57(cze czeVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = czeVar;
    }

    public d57(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new e23(executorService);
        this.c = new e23(executorService);
        Tasks.forResult(null);
        this.d = new e23(executorService2);
    }

    public d57(dq6 dq6Var) {
        this.a = (byte) 4;
        this.b = dq6Var;
        this.c = w;
        this.d = new int[32];
    }

    public d57(xa8 xa8Var) {
        this.a = (byte) 27;
        this.b = xa8Var;
        this.c = new ui2((byte) 0);
        this.d = new ArrayList();
    }

    public d57(bi4 bi4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = bi4Var;
    }

    public d57(g55 g55Var, m55 m55Var, m55 m55Var2, mef mefVar) {
        this.a = (byte) 20;
        wyh.h(m55Var != m55Var2, "Creating a self loop in the chain: %s", m55Var);
        this.b = m55Var;
        this.c = new fs6(g55Var, m55Var2, mefVar);
        this.d = mefVar;
    }

    public d57(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public d57(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public d57(byte[] bArr, we6 we6Var) {
        this.a = (byte) 13;
        this.b = bArr;
        this.c = null;
        this.d = we6Var;
    }

    public d57(c17 c17Var, we6 we6Var) {
        this.a = (byte) 13;
        this.b = c17Var.k;
        this.c = c17Var.n;
        this.d = we6Var;
    }

    public d57(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d57.<init>(java.lang.String):void");
    }

    public d57(j75 j75Var) {
        this.a = (byte) 6;
        this.b = j75Var;
        this.c = Choreographer.getInstance();
        this.d = new ap(this, (byte) 0);
    }

    public d57(c52 c52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 24;
        this.c = c52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public d57(byte b) {
        this.a = b;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void a0(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
