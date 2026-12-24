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
public class b57 implements yh6, o22, rjb, gf9, pj8 {
    public static int e;
    public static volatile b57 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final g13 n = new g13((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final y23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final th6 x = new th6(0, -9223372036854775807L);
    public static final th6 y = new th6(2, -9223372036854775807L);
    public static final th6 E = new th6(3, -9223372036854775807L);

    public b57(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        o47 o47Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = qtb.b;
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
                    o47Var = new o47(context, str);
                    this.b = o47Var;
                } else if (i3 >= 28) {
                    o47Var = new o47(context, str);
                    this.b = o47Var;
                } else {
                    o47Var = new o47(context, str);
                    this.b = o47Var;
                }
                o47 o47Var2 = o47Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                p0(new n47((byte) 1), new Handler(mainLooper));
                o47Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new xq4(context, o47Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            vi6.i("tag must not be null or empty");
            throw null;
        }
        vi6.i("context must not be null");
        throw null;
    }

    public static Bundle A0(Bundle bundle) {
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

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(b57.class.getClassLoader());
        }
    }

    public static b57 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new b57(context);
                }
            }
        }
        return f;
    }

    public static void f0(eh4 eh4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                eh4Var.b(str, "aqs.".concat(str2)).createNewFile();
            } catch (IOException e2) {
                Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
            }
        }
    }

    public static void l0(File file, File file2) {
        if (file2.isDirectory() && !file2.delete()) {
            Log.e("AtomicFile", "Failed to delete file which is a directory " + file2);
        }
        if (!file.renameTo(file2)) {
            Log.e("AtomicFile", "Failed to rename " + file + " to " + file2);
        }
    }

    public static final void u() {
        if (!((Boolean) new x23(0, s, y23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void v() {
        if (!((Boolean) new x23(0, s, y23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static md3 x(h07 h07Var) {
        String uri;
        boolean z;
        boolean z2;
        sl4 sl4Var = new sl4((byte) 5);
        byte[] bArr = null;
        sl4Var.d = null;
        Uri uri2 = h07Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = h07Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        vaf.f(z);
        obj.b = sl4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        pv5 pv5Var = h07Var.c;
        xv5 xv5Var = pv5Var.a;
        if (xv5Var == null) {
            xv5Var = pv5Var.c();
            pv5Var.a = xv5Var;
        }
        xmc n2 = xv5Var.n();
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
        int i = x61.a;
        llf llfVar = new llf((byte) 17);
        UUID uuid = h07Var.a;
        uuid.getClass();
        boolean z4 = h07Var.d;
        boolean z5 = h07Var.e;
        int[] e2 = p4f.e(h07Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            vaf.f(z2);
        }
        md3 md3Var = new md3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, llfVar);
        byte[] bArr2 = h07Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        vaf.p(md3Var.x.isEmpty());
        md3Var.L = bArr;
        return md3Var;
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
                        if (ow5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    @Override
    public final boolean B() {
        return false;
    }

    public final void B0(boolean z, float f2) {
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

    public final Object C(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (dgf.b()) {
            try {
                dgf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                ow5 ow5Var = (ow5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = ow5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            C(cls2, hashSet);
                        }
                    }
                }
                obj = ow5Var.b((Context) this.d);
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

    public final void C0() {
        boolean z;
        i57 i57Var = (i57) ((WeakReference) this.d).get();
        if (i57Var != null) {
            if (Looper.myLooper() == i57Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
        }
    }

    public final void E(iv2 iv2Var) {
        cf6 cf6Var;
        i57 i57Var = (i57) ((WeakReference) this.d).get();
        if (i57Var == null) {
            return;
        }
        C0();
        do {
            hv2 hv2Var = (hv2) iv2Var.c.poll();
            if (hv2Var == null) {
                iv2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(iv2Var.a);
            atomicReference.set(hv2Var.run());
            cf6Var = (cf6) atomicReference.get();
        } while (cf6Var.isDone());
        cf6Var.b(new op1(this, i57Var, iv2Var, (byte) 25), pr3.a);
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        wnb wnbVar;
        String str = (String) this.c;
        ps0 ps0Var = (ps0) this.d;
        long j3 = ps0Var.d;
        u22 u22Var = (u22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = u22Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof xv6) {
                    hkb l = hkb.l((xv6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    xnb D = xnb.D(ps0Var.a.getParentActivity(), ps0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (pk7.u1(i5).y2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (wnbVar = D.n) != null && wnbVar.getParent() == null) {
                                bm.w3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = bm.q;
                            rectF.set(0.0f, bm.M(100.0f), point.x, bm.M(100.0f) + point.y);
                            D.H = bm.M(8.0f);
                            D.r.c();
                            knb knbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            knbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            bm.i2(D.b);
                            hkb hkbVar = D.L1;
                            if (hkbVar != null) {
                                D.d1.setText(hkbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new gmb(D, (byte) 26));
                            D.b();
                        }
                    }
                    bm.h3(new cs0(u22Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final void F(final g47 g47Var) {
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).get(g47Var);
        if (iv2Var != null) {
            final mq8 mq8Var = iv2Var.g;
            iv2Var.g = mq8.b;
            iv2Var.c.add(new hv2(g47Var, mq8Var) {
                public final g47 b;

                @Override
                public final cf6 run() {
                    i57 i57Var = (i57) ((WeakReference) b57.this.d).get();
                    if (i57Var != null) {
                        i57Var.n(this.b);
                    }
                    return zu5.b;
                }
            });
            if (iv2Var.f) {
                return;
            }
            iv2Var.f = true;
            E(iv2Var);
        }
    }

    public final qu3 G(p07 p07Var) {
        md3 md3Var;
        p07Var.b.getClass();
        h07 h07Var = p07Var.b.c;
        if (h07Var == null) {
            return qu3.u;
        }
        synchronized (this.b) {
            if (!h07Var.equals((h07) this.c)) {
                this.c = h07Var;
                this.d = x(h07Var);
            }
            md3Var = (md3) this.d;
            md3Var.getClass();
        }
        return md3Var;
    }

    public final java.lang.Object H(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.H(android.graphics.Bitmap):java.lang.Object");
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return true;
    }

    public al0 J() {
        int[] iArr;
        vp6 vp6Var = (vp6) this.b;
        int i = vp6Var.a;
        int i2 = vp6Var.b;
        al0 al0Var = new al0(i, i2);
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
            byte[] b = vp6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = vp6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        al0Var.c(i27, i25);
                    }
                }
            }
            return al0Var;
        }
        throw gw7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((wh8) this.b).b).getChildAt(R(i));
    }

    public final int L() {
        return ((RecyclerView) ((wh8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final lv5 M() {
        C0();
        return lv5.q(((pt) this.b).values());
    }

    public final g47 N(Object obj) {
        C0();
        return (g47) ((pt) this.b).get(obj);
    }

    public final long O() {
        sd3 sd3Var = (sd3) this.d;
        if (sd3Var != null) {
            return sd3Var.d;
        }
        return -1L;
    }

    public final int R(int i) {
        jj2 jj2Var = (jj2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((wh8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int q = i - (i2 - jj2Var.q(i2));
                if (q == 0) {
                    while (jj2Var.u(i2)) {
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

    public final a01 S(g47 g47Var) {
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).get(g47Var);
        if (iv2Var != null) {
            return iv2Var.b;
        }
        return null;
    }

    public final View U(int i) {
        return ((RecyclerView) ((wh8) this.b).b).getChildAt(i);
    }

    public final int V() {
        return ((RecyclerView) ((wh8) this.b).b).getChildCount();
    }

    public final boolean W() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void X(View view) {
        ((ArrayList) this.d).add(view);
        wh8 wh8Var = (wh8) this.b;
        cj9 X = RecyclerView.X(view);
        if (X != null) {
            View view2 = X.a;
            RecyclerView recyclerView = (RecyclerView) wh8Var.b;
            int i = X.s;
            if (i != -1) {
                X.r = i;
            } else {
                WeakHashMap weakHashMap = cvc.a;
                X.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.g0()) {
                X.s = 4;
                recyclerView.L0.add(X);
                return;
            }
            WeakHashMap weakHashMap2 = cvc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void Y(defpackage.p93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.e79 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.Y(p93, android.net.Uri, java.util.Map, long, long, e79):void");
    }

    public final boolean Z(g47 g47Var) {
        C0();
        if (((pt) this.c).get(g47Var) != null) {
            return true;
        }
        return false;
    }

    public final void a(Object obj, g47 g47Var, mka mkaVar, mq8 mq8Var) {
        pt ptVar = (pt) this.c;
        C0();
        g47 N = N(obj);
        if (N == null) {
            ((pt) this.b).put(obj, g47Var);
            y4c y4cVar = y4c.a;
            dfc dfcVar = dfc.b;
            i57 i57Var = (i57) ((WeakReference) this.d).get();
            if (i57Var != null) {
                i57Var.t();
                br8 br8Var = i57Var.t;
                y4cVar = br8Var.T0();
                if (br8Var.m0(30)) {
                    dfcVar = br8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new nxa(0);
            ptVar.put(g47Var, new iv2(obj, obj2, mkaVar, mq8Var, y4cVar, dfcVar));
            return;
        }
        iv2 iv2Var = (iv2) ptVar.get(N);
        iv2Var.getClass();
        iv2Var.d = mkaVar;
        iv2Var.e = mq8Var;
    }

    public final boolean a0() {
        if (((uh6) this.c) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(View view, vf9 vf9Var, boolean z, boolean z2) {
        wf9 wf9Var;
        float f2;
        float f3;
        boolean z3;
        zv1 zv1Var = (zv1) this.d;
        rg0 K6 = zv1Var.K6(((fc7) this.b).i1(), true);
        tf9 tf9Var = null;
        if (K6 instanceof yd2) {
            wf9Var = ((yd2) K6).O;
        } else if (K6 instanceof im1) {
            wf9Var = ((im1) K6).a0;
        } else {
            wf9Var = null;
        }
        if (wf9Var != null) {
            tf9Var = wf9Var.k(vf9Var);
        }
        if (tf9Var != null) {
            f3 = (tf9Var.A / 2.0f) + wf9Var.c + tf9Var.x;
            f2 = (tf9Var.z / 2.0f) + wf9Var.b + tf9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (vf9Var != null && vf9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        zv1Var.vb(K6, (fc7) this.b, (hf9) this.c, view, f2, f3, vf9Var, false, z3, z2, false);
    }

    public final boolean b0(g47 g47Var, int i) {
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).get(g47Var);
        i57 i57Var = (i57) ((WeakReference) this.d).get();
        if (iv2Var != null && iv2Var.e.a(i) && i57Var != null) {
            i57Var.t();
            if (i57Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean c() {
        return true;
    }

    public final boolean c0(g47 g47Var, int i) {
        boolean z;
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).get(g47Var);
        if (iv2Var != null) {
            mka mkaVar = iv2Var.d;
            mkaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            vaf.e("Use contains(Command) for custom command", z);
            for (lka lkaVar : mkaVar.a) {
                if (lkaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final boolean d0(g47 g47Var, lka lkaVar) {
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).get(g47Var);
        if (iv2Var != null) {
            xv5 xv5Var = iv2Var.d.a;
            lkaVar.getClass();
            if (xv5Var.contains(lkaVar) || lp2.i(lkaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(g47 g47Var, int i, hv2 hv2Var) {
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).get(g47Var);
        if (iv2Var != null) {
            mq8 mq8Var = iv2Var.g;
            mq8Var.getClass();
            lq8 lq8Var = new lq8(mq8Var);
            lq8Var.a.b(i);
            iv2Var.g = lq8Var.b();
            iv2Var.c.add(hv2Var);
        }
    }

    @Override
    public final void f() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            uh6 uh6Var = (uh6) this.c;
            if (uh6Var != null) {
                int i = uh6Var.a;
                IOException iOException2 = uh6Var.e;
                if (iOException2 != null && uh6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void g(ak2 ak2Var) {
        if (((xj2) this.b) == null) {
            this.b = new xj2();
        }
        for (int i = 0; i < ak2Var.a.size(); i++) {
            xj2 xj2Var = (xj2) this.b;
            zj2 c = ak2Var.c(i);
            xj2Var.h.put(c.d, c);
            xj2Var.g();
        }
    }

    public final void g0(wh6 wh6Var) {
        ok9 ok9Var = (ok9) this.b;
        uh6 uh6Var = (uh6) this.c;
        if (uh6Var != null) {
            uh6Var.a(true);
        }
        if (wh6Var != null) {
            ok9Var.execute(new gx3(wh6Var, (byte) 24));
        }
        ad5 ad5Var = ok9Var.b;
        ok9Var.a.shutdown();
    }

    public final void h0() {
        RecyclerView recyclerView;
        int i;
        ((jj2) this.c).y();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((wh8) this.b).b;
            if (size < 0) {
                break;
            }
            cj9 X = RecyclerView.X((View) arrayList.get(size));
            if (X != null) {
                int i2 = X.r;
                if (recyclerView.g0()) {
                    X.s = i2;
                    recyclerView.L0.add(X);
                } else {
                    View view = X.a;
                    WeakHashMap weakHashMap = cvc.a;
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

    public final void i(int i, View view, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((wh8) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((jj2) this.c).v(R, z);
        if (z) {
            X(view);
        }
        recyclerView.addView(view, R);
        cj9 X = RecyclerView.X(view);
        recyclerView.k0(view);
        gi9 gi9Var = recyclerView.x;
        if (gi9Var != null && X != null) {
            gi9Var.y(X);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((pi9) recyclerView.Q.get(size)).c(view);
            }
        }
    }

    public final void i0(g47 g47Var) {
        ArrayList arrayList;
        C0();
        iv2 iv2Var = (iv2) ((pt) this.c).remove(g47Var);
        if (iv2Var != null) {
            ((pt) this.b).remove(iv2Var.a);
            a01 a01Var = iv2Var.b;
            synchronized (a01Var.c) {
                a01Var.b = true;
                arrayList = new ArrayList(((pt) a01Var.d).values());
                ((pt) a01Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ija) obj).o();
            }
            i57 i57Var = (i57) ((WeakReference) this.d).get();
            if (i57Var != null && !i57Var.i()) {
                spc.X(i57Var.l, new fv2(i57Var, g47Var, (byte) 0));
            }
        }
    }

    public final void j(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((wh8) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((jj2) this.c).v(R, z);
        if (z) {
            X(view);
        }
        cj9 X = RecyclerView.X(view);
        if (X != null) {
            if (!X.l() && !X.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + X + recyclerView.F());
            }
            X.l &= -257;
        }
        RecyclerView.c(recyclerView, view, R, layoutParams);
    }

    public final void k0(ak2 ak2Var) {
        if (((xj2) this.b) != null) {
            for (int i = 0; i < ak2Var.a.size(); i++) {
                xj2 xj2Var = (xj2) this.b;
                xj2Var.h.remove(ak2Var.c(i).d);
                xj2Var.g();
            }
        }
    }

    public final cc0 l() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((fx8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new cc0((String) this.b, (byte[]) this.c, (fx8) this.d);
        }
        cub.b("Missing required properties:".concat(str));
        return null;
    }

    @Override
    public final void m() {
        ((b52) this.c).f0.A();
    }

    public final void n() {
        uh6 uh6Var = (uh6) this.c;
        uh6Var.getClass();
        uh6Var.a(false);
    }

    public final void n0(boolean z) {
        ((o47) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw j47.l(it);
    }

    @Override
    public final void o(ArrayList arrayList) {
        switch (this.a) {
            case 14:
                vd1 vd1Var = (vd1) this.c;
                if (vd1Var.getParent() == null) {
                    ((qd1) this.d).b.u();
                    return;
                } else {
                    vd1Var.setSegments(arrayList);
                    return;
                }
            default:
                p92 p92Var = (p92) this.b;
                View view = p92Var.a;
                if (p92Var.c == ((wjb[]) this.c)[0]) {
                    p92Var.d = arrayList;
                    if (view.isAttachedToWindow()) {
                        view.invalidate();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            hed.e("Null backendName");
        }
    }

    @Override
    public final boolean p() {
        return false;
    }

    public final void p0(n47 n47Var, Handler handler) {
        o47 o47Var = (o47) this.b;
        if (n47Var == null) {
            o47Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        o47Var.d(n47Var, handler);
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            b52 b52Var = (b52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            u22 u22Var = b52Var.d;
            if (!hashMap.isEmpty() && b52Var.f0 != null && !b52Var.W) {
                b52Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof xv6) {
                        xv6 xv6Var = (xv6) obj;
                        String str2 = xv6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = xv6Var.I;
                        }
                        obj2.e = xv6Var.c;
                        obj2.f = xv6Var.g;
                        obj2.k = xv6Var.s;
                        obj2.o = xv6Var.b;
                        CharSequence charSequence = xv6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = xv6Var.n;
                        obj2.j = xv6Var.r;
                        obj2.h = xv6Var.x;
                    }
                }
                dk.X(u22Var.N2, u22Var.j0(), arrayList2.size() + u22Var.e0(), new n42(b52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void q0(uj2 uj2Var) {
        ak2 ak2Var;
        ak2 ak2Var2 = (ak2) this.c;
        if (ak2Var2 != null && ((uj2) this.d) == null && uj2Var != null) {
            g(ak2Var2);
        }
        if (((uj2) this.d) != null && (ak2Var = (ak2) this.c) != null && uj2Var == null) {
            k0(ak2Var);
        }
        uj2 uj2Var2 = (uj2) this.d;
        if (uj2Var2 != null) {
            sk9 sk9Var = uj2Var2.a;
            saf.e("Must be called from the main thread.");
            sk9Var.i.remove(uj2Var2);
        }
        if (uj2Var != null) {
            uj2Var.a.p(uj2Var);
            ak2 ak2Var3 = (ak2) this.c;
            if (ak2Var3 != null) {
                uj2Var.d = ak2Var3;
                uj2Var.g = 0;
                uj2Var.h = 0;
                uj2Var.p();
            }
        }
        this.d = uj2Var;
    }

    @Override
    public final void r(long j, long j2, boolean z) {
        switch (this.a) {
            case 14:
                ((rd1) this.b).h(j, j2, z);
                return;
            default:
                return;
        }
    }

    public final void r0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        o47 o47Var = (o47) this.b;
        o47Var.h = mediaMetadataCompat;
        MediaSession mediaSession = o47Var.a;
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
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    public final void s0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.s0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override
    public final void t() {
        switch (this.a) {
            case 14:
                qd1 qd1Var = (qd1) this.d;
                pd1 pd1Var = qd1Var.a;
                rd1 rd1Var = qd1Var.c;
                if (rd1Var != null) {
                    rd1Var.e();
                    qd1Var.c = null;
                }
                vd1 vd1Var = (vd1) this.c;
                if (vd1Var.getParent() != null) {
                    pd1Var.t0(vd1Var);
                }
                new j41(pd1Var.r(), pd1Var.v()).Q(2131624012, 36, wi6.M0(2131744187, null)).k(true);
                return;
            default:
                if (((p92) this.b).c == ((wjb[]) this.c)[0]) {
                    q92.e((View) this.d);
                    return;
                }
                return;
        }
    }

    public final void t0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", j47.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    vi6.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        o47 o47Var = (o47) this.b;
        MediaSession mediaSession = o47Var.a;
        o47Var.g = arrayList;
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
                queueItem = x47.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final String toString() {
        switch (this.a) {
            case 22:
                return ((jj2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void v0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.v0(int):void");
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.w0(int):void");
    }

    public final void x0(vh6 vh6Var, sh6 sh6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        uh6 uh6Var = new uh6(this, myLooper, vh6Var, sh6Var, i, SystemClock.elapsedRealtime());
        if (((uh6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        vaf.p(z);
        this.c = uh6Var;
        uh6Var.b();
    }

    public final FileOutputStream y0() {
        File file = (File) this.c;
        File file2 = (File) this.d;
        if (file2.exists()) {
            l0(file2, (File) this.b);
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
            vg.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void z(int i) {
        cj9 X;
        int R = R(i);
        ((jj2) this.c).w(R);
        RecyclerView recyclerView = (RecyclerView) ((wh8) this.b).b;
        View childAt = recyclerView.getChildAt(R);
        if (childAt != null && (X = RecyclerView.X(childAt)) != null) {
            if (X.l() && !X.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + X + recyclerView.F());
            }
            X.a(256);
        }
        RecyclerView.d(recyclerView, R);
    }

    public final void z0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            wh8 wh8Var = (wh8) this.b;
            cj9 X = RecyclerView.X(view);
            if (X != null) {
                RecyclerView recyclerView = (RecyclerView) wh8Var.b;
                int i = X.r;
                if (recyclerView.g0()) {
                    X.s = i;
                    recyclerView.L0.add(X);
                } else {
                    View view2 = X.a;
                    WeakHashMap weakHashMap = cvc.a;
                    view2.setImportantForAccessibility(i);
                }
                X.r = 0;
            }
        }
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void k(Editable editable) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    private final void e0(long j, long j2, boolean z) {
    }

    public b57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public b57(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public b57(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public b57(CastDevice castDevice, w0g w0gVar) {
        this.a = (byte) 15;
        saf.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = w0gVar;
    }

    public b57(xhc xhcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = xhcVar;
    }

    public b57(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new w23(executorService);
        this.c = new w23(executorService);
        Tasks.forResult(null);
        this.d = new w23(executorService2);
    }

    public b57(vp6 vp6Var) {
        this.a = (byte) 4;
        this.b = vp6Var;
        this.c = w;
        this.d = new int[32];
    }

    public b57() {
        this.a = (byte) 29;
        this.b = new Object();
    }

    public b57(wh8 wh8Var) {
        this.a = (byte) 22;
        this.b = wh8Var;
        this.c = new jj2((byte) 0);
        this.d = new ArrayList();
    }

    public b57(eh4 eh4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = eh4Var;
    }

    public b57(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public b57(i57 i57Var) {
        this.a = (byte) 26;
        this.b = new nxa(0);
        this.c = new nxa(0);
        this.d = new WeakReference(i57Var);
    }

    public b57(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public b57(byte[] bArr, cf6 cf6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = cf6Var;
    }

    public b57(x07 x07Var, cf6 cf6Var) {
        this.a = (byte) 12;
        this.b = x07Var.k;
        this.c = x07Var.n;
        this.d = cf6Var;
    }

    public b57(w30[] w30VarArr) {
        this.a = (byte) 28;
        ?? ng0Var = new ng0();
        ng0Var.m = 0;
        ng0Var.o = 0;
        ng0Var.p = 0;
        byte[] bArr = spc.b;
        ng0Var.n = bArr;
        ng0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        s30 s30Var = s30.e;
        obj.d = s30Var;
        obj.e = s30Var;
        obj.f = s30Var;
        obj.g = s30Var;
        ByteBuffer byteBuffer = w30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        w30[] w30VarArr2 = new w30[w30VarArr.length + 2];
        this.b = w30VarArr2;
        System.arraycopy(w30VarArr, 0, w30VarArr2, 0, w30VarArr.length);
        this.c = ng0Var;
        this.d = obj;
        w30VarArr2[w30VarArr.length] = ng0Var;
        w30VarArr2[w30VarArr.length + 1] = obj;
    }

    public b57(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b57.<init>(java.lang.String):void");
    }

    public b57(d65 d65Var) {
        this.a = (byte) 6;
        this.b = d65Var;
        this.c = Choreographer.getInstance();
        this.d = new oo(this, (byte) 0);
    }

    public b57(b52 b52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = b52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public b57(byte b) {
        this.a = b;
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void w(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
