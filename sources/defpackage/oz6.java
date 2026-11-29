package defpackage;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.net.Uri;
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
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public class oz6 implements qc6, m22, jab, w69, qb8 {
    public static int e;
    public static volatile oz6 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final yz2 n = new yz2((byte) 0);
    public static final ta r = new ta((byte) 29);
    public static final p13 s = new Object();
    public static final byte[] w = new byte[0];
    public static final lc6 x = new lc6(0, -9223372036854775807L);
    public static final lc6 y = new lc6(2, -9223372036854775807L);
    public static final lc6 E = new lc6(3, -9223372036854775807L);

    public oz6(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        bz6 bz6Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = dkb.b;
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
                    bz6Var = new bz6(context, str);
                    this.b = bz6Var;
                } else if (i3 >= 28) {
                    bz6Var = new bz6(context, str);
                    this.b = bz6Var;
                } else {
                    bz6Var = new bz6(context, str);
                    this.b = bz6Var;
                }
                bz6 bz6Var2 = bz6Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                l0(new az6((byte) 1), new Handler(mainLooper));
                bz6Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new do4(context, bz6Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            no5.i("tag must not be null or empty");
            throw null;
        }
        no5.i("context must not be null");
        throw null;
    }

    public static void C(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(oz6.class.getClassLoader());
        }
    }

    public static oz6 O(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new oz6(context);
                }
            }
        }
        return f;
    }

    public static void b0(je4 je4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                je4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void i0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void w() {
        if (!((Boolean) new o13(0, s, p13.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void x() {
        if (!((Boolean) new o13(0, s, p13.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static ec3 y(vu6 vu6Var) {
        String uri;
        boolean z;
        boolean z2;
        bj4 bj4Var = new bj4((byte) 5);
        byte[] bArr = null;
        bj4Var.d = null;
        Uri uri2 = vu6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = vu6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        kze.f(z);
        obj.b = bj4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        oq5 oq5Var = vu6Var.c;
        wq5 wq5Var = oq5Var.a;
        if (wq5Var == null) {
            wq5Var = oq5Var.c();
            oq5Var.a = wq5Var;
        }
        xcc n2 = wq5Var.n();
        while (n2.hasNext()) {
            Map.Entry entry = (Map.Entry) n2.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) obj.d)) {
                ((HashMap) obj.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = o61.a;
        iaf iafVar = new iaf((byte) 17);
        UUID uuid = vu6Var.a;
        uuid.getClass();
        boolean z4 = vu6Var.d;
        boolean z5 = vu6Var.e;
        int[] e2 = ite.e(vu6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            kze.f(z2);
        }
        ec3 ec3Var = new ec3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, iafVar);
        byte[] bArr2 = vu6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        kze.p(ec3Var.x.isEmpty());
        ec3Var.L = bArr;
        return ec3Var;
    }

    public static Bundle y0(Bundle bundle) {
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

    public final void A(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (nr5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    B((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final void A0(boolean z, float f2) {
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

    public final Object B(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (a4f.b()) {
            try {
                a4f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                nr5 nr5Var = (nr5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = nr5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            B(cls2, hashSet);
                        }
                    }
                }
                obj = nr5Var.b((Context) this.d);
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

    public final void B0() {
        boolean z;
        vz6 vz6Var = (vz6) ((WeakReference) this.d).get();
        if (vz6Var != null) {
            if (Looper.myLooper() == vz6Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
        }
    }

    public final void D(au2 au2Var) {
        v96 v96Var;
        vz6 vz6Var = (vz6) ((WeakReference) this.d).get();
        if (vz6Var == null) {
            return;
        }
        B0();
        do {
            zt2 zt2Var = (zt2) au2Var.c.poll();
            if (zt2Var == null) {
                au2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            M(au2Var.a);
            atomicReference.set(zt2Var.run());
            v96Var = (v96) atomicReference.get();
        } while (v96Var.isDone());
        v96Var.b(new oo1(this, vz6Var, au2Var, (byte) 27), tp3.a);
    }

    public final void E(final uy6 uy6Var) {
        B0();
        au2 au2Var = (au2) ((qt) this.c).get(uy6Var);
        if (au2Var != null) {
            final ki8 ki8Var = au2Var.g;
            au2Var.g = ki8.b;
            au2Var.c.add(new zt2(uy6Var, ki8Var) {
                public final uy6 b;

                @Override
                public final v96 run() {
                    vz6 vz6Var = (vz6) ((WeakReference) oz6.this.d).get();
                    if (vz6Var != null) {
                        vz6Var.n(this.b);
                    }
                    return yp5.b;
                }
            });
            if (au2Var.f) {
                return;
            }
            au2Var.f = true;
            D(au2Var);
        }
    }

    public final xs3 F(dv6 dv6Var) {
        ec3 ec3Var;
        dv6Var.b.getClass();
        vu6 vu6Var = dv6Var.b.c;
        if (vu6Var == null) {
            return xs3.u;
        }
        synchronized (this.b) {
            if (!vu6Var.equals((vu6) this.c)) {
                this.c = vu6Var;
                this.d = y(vu6Var);
            }
            ec3Var = (ec3) this.d;
            ec3Var.getClass();
        }
        return ec3Var;
    }

    public final Object G(Bitmap bitmap) {
        tk0 tk0Var = (tk0) this.b;
        if (tk0Var.a(bitmap)) {
            this.d = ((yk0) this.c).a(bitmap);
            tk0Var.b(bitmap);
        }
        return this.d;
    }

    public rk0 H() {
        int[] iArr;
        kk6 kk6Var = (kk6) this.b;
        int i = kk6Var.a;
        int i2 = kk6Var.b;
        rk0 rk0Var = new rk0(i, i2);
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
            byte[] b = kk6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = kk6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        rk0Var.c(i27, i25);
                    }
                }
            }
            return rk0Var;
        }
        throw yo7.a();
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        reb rebVar;
        String str = (String) this.c;
        ks0 ks0Var = (ks0) this.d;
        long j3 = ks0Var.d;
        o22 o22Var = (o22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof lq6) {
                    zab l = zab.l((lq6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    seb D = seb.D(ks0Var.a.getParentActivity(), ks0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (ye7.t1(i5).y2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (rebVar = D.n) != null && rebVar.getParent() == null) {
                                hm.s3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = hm.q;
                            rectF.set(0.0f, hm.L(100.0f), point.x, hm.L(100.0f) + point.y);
                            D.H = hm.L(8.0f);
                            D.r.c();
                            feb febVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            febVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            hm.e2(D.b);
                            zab zabVar = D.L1;
                            if (zabVar != null) {
                                D.d1.setText(zabVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new bdb(D, (byte) 27));
                            D.b();
                        }
                    }
                    hm.d3(new vr0(o22Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final View I(int i) {
        return ((RecyclerView) ((a54) this.b).b).getChildAt(P(i));
    }

    @Override
    public final boolean J() {
        return false;
    }

    public final int K() {
        return ((RecyclerView) ((a54) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final kq5 L() {
        B0();
        return kq5.q(((qt) this.b).values());
    }

    public final uy6 M(Object obj) {
        B0();
        return (uy6) ((qt) this.b).get(obj);
    }

    public final long N() {
        kc3 kc3Var = (kc3) this.d;
        if (kc3Var != null) {
            return kc3Var.d;
        }
        return -1L;
    }

    @Override
    public final boolean O0() {
        return true;
    }

    public final int P(int i) {
        gi2 gi2Var = (gi2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((a54) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int q = i - (i2 - gi2Var.q(i2));
                if (q == 0) {
                    while (gi2Var.x(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += q;
            }
            return -1;
        }
        return -1;
    }

    public final vz0 Q(uy6 uy6Var) {
        B0();
        au2 au2Var = (au2) ((qt) this.c).get(uy6Var);
        if (au2Var != null) {
            return au2Var.b;
        }
        return null;
    }

    public final View R(int i) {
        return ((RecyclerView) ((a54) this.b).b).getChildAt(i);
    }

    public final int S() {
        return ((RecyclerView) ((a54) this.b).b).getChildCount();
    }

    public final boolean T() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void U(View view) {
        ((ArrayList) this.d).add(view);
        a54 a54Var = (a54) this.b;
        xa9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) a54Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = lkc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = lkc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void V(defpackage.h83 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.ry8 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz6.V(h83, android.net.Uri, java.util.Map, long, long, ry8):void");
    }

    public final boolean W(uy6 uy6Var) {
        B0();
        if (((qt) this.c).get(uy6Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean X() {
        if (((mc6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final boolean Y(uy6 uy6Var, int i) {
        B0();
        au2 au2Var = (au2) ((qt) this.c).get(uy6Var);
        vz6 vz6Var = (vz6) ((WeakReference) this.d).get();
        if (au2Var != null && au2Var.e.a(i) && vz6Var != null) {
            vz6Var.t();
            if (vz6Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean Z(uy6 uy6Var, int i) {
        boolean z;
        B0();
        au2 au2Var = (au2) ((qt) this.c).get(uy6Var);
        if (au2Var != null) {
            bca bcaVar = au2Var.d;
            bcaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            kze.e("Use contains(Command) for custom command", z);
            for (aca acaVar : bcaVar.a) {
                if (acaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void a(android.view.View r13, defpackage.l79 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz6.a(android.view.View, l79, boolean, boolean):void");
    }

    public final boolean a0(uy6 uy6Var, aca acaVar) {
        B0();
        au2 au2Var = (au2) ((qt) this.c).get(uy6Var);
        if (au2Var != null) {
            wq5 wq5Var = au2Var.d.a;
            acaVar.getClass();
            if (wq5Var.contains(acaVar) || io2.i(acaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    public final void c0(oc6 oc6Var) {
        jc9 jc9Var = (jc9) this.b;
        mc6 mc6Var = (mc6) this.c;
        if (mc6Var != null) {
            mc6Var.a(true);
        }
        if (oc6Var != null) {
            jc9Var.execute(new e14(oc6Var, (byte) 22));
        }
        no5 no5Var = jc9Var.b;
        jc9Var.a.shutdown();
    }

    @Override
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    @Override
    public final void d(ArrayList arrayList) {
        md1 md1Var = (md1) this.c;
        if (md1Var.getParent() == null) {
            ((id1) this.d).b.i();
        } else {
            md1Var.setSegments(arrayList);
        }
    }

    public final void d0(nk nkVar) {
        ti8 ti8Var = (ti8) ((HashMap) this.b).remove(nkVar);
        ti8Var.getClass();
        ld3 ld3Var = (ld3) ((md3) this.d).o.get(ti8Var);
        if (ld3Var != null) {
            synchronized (ld3Var) {
                ld3Var.d--;
            }
        }
    }

    @Override
    public final void e(long j, long j2, boolean z) {
        ((je4) this.b).f(j, j2, z);
    }

    public final void e0() {
        RecyclerView recyclerView;
        int i;
        ((gi2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((a54) this.b).b;
            if (size < 0) {
                break;
            }
            xa9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = lkc.a;
                    view.setImportantForAccessibility(i2);
                }
                V.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            mc6 mc6Var = (mc6) this.c;
            if (mc6Var != null) {
                int i = mc6Var.a;
                IOException iOException2 = mc6Var.e;
                if (iOException2 != null && mc6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void g0(uy6 uy6Var) {
        ArrayList arrayList;
        B0();
        au2 au2Var = (au2) ((qt) this.c).remove(uy6Var);
        if (au2Var != null) {
            ((qt) this.b).remove(au2Var.a);
            vz0 vz0Var = au2Var.b;
            synchronized (vz0Var.c) {
                vz0Var.b = true;
                arrayList = new ArrayList(((qt) vz0Var.d).values());
                ((qt) vz0Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((cba) obj).o();
            }
            vz6 vz6Var = (vz6) ((WeakReference) this.d).get();
            if (vz6Var != null && !vz6Var.i()) {
                ifc.X(vz6Var.l, new xt2(vz6Var, uy6Var, (byte) 0));
            }
        }
    }

    @Override
    public final void h() {
        id1 id1Var = (id1) this.d;
        hd1 hd1Var = id1Var.a;
        je4 je4Var = id1Var.c;
        if (je4Var != null) {
            je4Var.f = null;
            v31 v31Var = (v31) je4Var.g;
            if (v31Var != null) {
                v31Var.b();
                je4Var.g = null;
            }
            id1Var.c = null;
        }
        md1 md1Var = (md1) this.c;
        if (md1Var.getParent() != null) {
            hd1Var.M(md1Var);
        }
        new d41(hd1Var.m(), hd1Var.n()).Q(2131624012, 36, nd6.M0(2131744331, null)).k(true);
    }

    public final void h0(xi2 xi2Var) {
        if (((ui2) this.b) != null) {
            for (int i = 0; i < xi2Var.a.size(); i++) {
                ui2 ui2Var = (ui2) this.b;
                ui2Var.h.remove(xi2Var.c(i).d);
                ui2Var.g();
            }
        }
    }

    public final void i(Object obj, uy6 uy6Var, bca bcaVar, ki8 ki8Var) {
        qt qtVar = (qt) this.c;
        B0();
        uy6 M = M(obj);
        if (M == null) {
            ((qt) this.b).put(obj, uy6Var);
            cvb cvbVar = cvb.a;
            g5c g5cVar = g5c.b;
            vz6 vz6Var = (vz6) ((WeakReference) this.d).get();
            if (vz6Var != null) {
                vz6Var.t();
                zi8 zi8Var = vz6Var.t;
                cvbVar = zi8Var.T0();
                if (zi8Var.m0(30)) {
                    g5cVar = zi8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new poa(0);
            qtVar.put(uy6Var, new au2(obj, obj2, bcaVar, ki8Var, cvbVar, g5cVar));
            return;
        }
        au2 au2Var = (au2) qtVar.get(M);
        au2Var.getClass();
        au2Var.d = bcaVar;
        au2Var.e = ki8Var;
    }

    public final void j0(boolean z) {
        ((bz6) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw ow6.l(it);
    }

    public final void k0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            w3d.j("Null backendName");
        }
    }

    public final void l0(az6 az6Var, Handler handler) {
        bz6 bz6Var = (bz6) this.b;
        if (az6Var == null) {
            bz6Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        bz6Var.d(az6Var, handler);
    }

    @Override
    public final boolean n() {
        return false;
    }

    public final void n0(ri2 ri2Var) {
        xi2 xi2Var;
        xi2 xi2Var2 = (xi2) this.c;
        if (xi2Var2 != null && ((ri2) this.d) == null && ri2Var != null) {
            q(xi2Var2);
        }
        if (((ri2) this.d) != null && (xi2Var = (xi2) this.c) != null && ri2Var == null) {
            h0(xi2Var);
        }
        ri2 ri2Var2 = (ri2) this.d;
        if (ri2Var2 != null) {
            nc9 nc9Var = ri2Var2.a;
            hze.e("Must be called from the main thread.");
            nc9Var.i.remove(ri2Var2);
        }
        if (ri2Var != null) {
            ri2Var.a.p(ri2Var);
            xi2 xi2Var3 = (xi2) this.c;
            if (xi2Var3 != null) {
                ri2Var.d = xi2Var3;
                ri2Var.g = 0;
                ri2Var.h = 0;
                ri2Var.p();
            }
        }
        this.d = ri2Var;
    }

    public final void o(uy6 uy6Var, int i, zt2 zt2Var) {
        B0();
        au2 au2Var = (au2) ((qt) this.c).get(uy6Var);
        if (au2Var != null) {
            ki8 ki8Var = au2Var.g;
            ki8Var.getClass();
            ji8 ji8Var = new ji8(ki8Var);
            ji8Var.a.b(i);
            au2Var.g = ji8Var.b();
            au2Var.c.add(zt2Var);
        }
    }

    public final void o0(MediaMetadataCompat mediaMetadataCompat) {
        bz6 bz6Var = (bz6) this.b;
        bz6Var.h = mediaMetadataCompat;
        MediaSession mediaSession = bz6Var.a;
        if (mediaMetadataCompat.b == null) {
            Parcel obtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        mediaSession.setMetadata(mediaMetadataCompat.b);
    }

    @Override
    public final void p() {
        ((v42) this.c).R.y();
    }

    public final void p0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz6.p0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void q(xi2 xi2Var) {
        if (((ui2) this.b) == null) {
            this.b = new ui2();
        }
        for (int i = 0; i < xi2Var.a.size(); i++) {
            ui2 ui2Var = (ui2) this.b;
            wi2 c = xi2Var.c(i);
            ui2Var.h.put(c.d, c);
            ui2Var.g();
        }
    }

    public final void q0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", ow6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    no5.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        bz6 bz6Var = (bz6) this.b;
        MediaSession mediaSession = bz6Var.a;
        bz6Var.g = arrayList;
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
                queueItem = kz6.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void r(int i, View view, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((a54) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((gi2) this.c).y(P, z);
        if (z) {
            U(view);
        }
        recyclerView.addView(view, P);
        xa9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        aa9 aa9Var = recyclerView.x;
        if (aa9Var != null && V != null) {
            aa9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ka9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void r0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz6.r0(int):void");
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            v42 v42Var = (v42) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            o22 o22Var = v42Var.b;
            if (!hashMap.isEmpty() && v42Var.R != null && !v42Var.L) {
                v42Var.L = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof lq6) {
                        lq6 lq6Var = (lq6) obj;
                        String str2 = lq6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = lq6Var.I;
                        }
                        obj2.e = lq6Var.c;
                        obj2.f = lq6Var.g;
                        obj2.k = lq6Var.s;
                        obj2.o = lq6Var.b;
                        CharSequence charSequence = lq6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = lq6Var.n;
                        obj2.j = lq6Var.r;
                        obj2.h = lq6Var.x;
                    }
                }
                jk.X(o22Var.G3, o22Var.W0(), arrayList2.size() + o22Var.S0(), new h42(v42Var, i, arrayList2, z2, (byte) 0));
            }
        }
    }

    public final void s0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz6.s0(int):void");
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((a54) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((gi2) this.c).y(P, z);
        if (z) {
            U(view);
        }
        xa9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, P, layoutParams);
    }

    public final void t0(nc6 nc6Var, kc6 kc6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        mc6 mc6Var = new mc6(this, myLooper, nc6Var, kc6Var, i, SystemClock.elapsedRealtime());
        if (((mc6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        this.c = mc6Var;
        mc6Var.b();
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((gi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final tb0 u() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((dp8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new tb0((String) this.b, (byte[]) this.c, (dp8) this.d);
        }
        okb.g("Missing required properties:".concat(str));
        return null;
    }

    public final FileOutputStream u0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            i0(file2, (File) this.b);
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
            bh.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void v() {
        mc6 mc6Var = (mc6) this.c;
        mc6Var.getClass();
        mc6Var.a(false);
    }

    public final synchronized void w0() {
        ((md3) this.d).c.E();
    }

    public final void x0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            a54 a54Var = (a54) this.b;
            xa9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) a54Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = lkc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final void z(int i) {
        xa9 V;
        int P = P(i);
        ((gi2) this.c).z(P);
        RecyclerView recyclerView = (RecyclerView) ((a54) this.b).b;
        View childAt = recyclerView.getChildAt(P);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, P);
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void l(Editable editable) {
    }

    @Override
    public final void v0(Object obj) {
    }

    public oz6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public oz6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public oz6(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public oz6(CastDevice castDevice, tpf tpfVar) {
        this.a = (byte) 15;
        hze.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = tpfVar;
    }

    public oz6(yk0 yk0Var) {
        this.a = (byte) 9;
        this.b = new tk0();
        this.c = yk0Var;
    }

    public oz6(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new n13(executorService);
        this.c = new n13(executorService);
        Tasks.forResult(null);
        this.d = new n13(executorService2);
    }

    public oz6(kk6 kk6Var) {
        this.a = (byte) 4;
        this.b = kk6Var;
        this.c = w;
        this.d = new int[32];
    }

    public oz6() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public oz6(a54 a54Var) {
        this.a = (byte) 21;
        this.b = a54Var;
        this.c = new gi2((byte) 0);
        this.d = new ArrayList();
    }

    public oz6(je4 je4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = je4Var;
    }

    public oz6(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public oz6(vz6 vz6Var) {
        this.a = (byte) 25;
        this.b = new poa(0);
        this.c = new poa(0);
        this.d = new WeakReference(vz6Var);
    }

    public oz6(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public oz6(byte[] bArr, v96 v96Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = v96Var;
    }

    public oz6(lv6 lv6Var, v96 v96Var) {
        this.a = (byte) 12;
        this.b = lv6Var.k;
        this.c = lv6Var.n;
        this.d = v96Var;
    }

    public oz6(p30[] p30VarArr) {
        this.a = (byte) 27;
        ?? eg0Var = new eg0();
        eg0Var.m = 0;
        eg0Var.o = 0;
        eg0Var.p = 0;
        byte[] bArr = ifc.b;
        eg0Var.n = bArr;
        eg0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        l30 l30Var = l30.e;
        obj.d = l30Var;
        obj.e = l30Var;
        obj.f = l30Var;
        obj.g = l30Var;
        ByteBuffer byteBuffer = p30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        p30[] p30VarArr2 = new p30[p30VarArr.length + 2];
        this.b = p30VarArr2;
        System.arraycopy(p30VarArr, 0, p30VarArr2, 0, p30VarArr.length);
        this.c = eg0Var;
        this.d = obj;
        p30VarArr2[p30VarArr.length] = eg0Var;
        p30VarArr2[p30VarArr.length + 1] = obj;
    }

    public oz6(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oz6.<init>(java.lang.String):void");
    }

    public oz6(p15 p15Var) {
        this.a = (byte) 6;
        this.b = p15Var;
        this.c = Choreographer.getInstance();
        this.d = new oo(this, (byte) 0);
    }

    public oz6(v42 v42Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = v42Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public oz6(byte b) {
        this.a = b;
    }

    public oz6(md3 md3Var, ti8 ti8Var) {
        this.a = (byte) 29;
        this.d = md3Var;
        this.b = new HashMap();
        this.c = ti8Var;
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
