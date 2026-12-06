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
public class f27 implements hf6, v22, efb, hb9, xf8 {
    public static int e;
    public static volatile f27 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final u03 n = new u03((byte) 0);
    public static final va r = new va((byte) 29);
    public static final l23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final cf6 x = new cf6(0, -9223372036854775807L);
    public static final cf6 y = new cf6(2, -9223372036854775807L);
    public static final cf6 E = new cf6(3, -9223372036854775807L);

    public f27(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        s17 s17Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = uob.b;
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
                    s17Var = new s17(context, str);
                    this.b = s17Var;
                } else if (i3 >= 28) {
                    s17Var = new s17(context, str);
                    this.b = s17Var;
                } else {
                    s17Var = new s17(context, str);
                    this.b = s17Var;
                }
                s17 s17Var2 = s17Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                p0(new r17((byte) 1), new Handler(mainLooper));
                s17Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new et4(context, s17Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            eg6.i("tag must not be null or empty");
            throw null;
        }
        eg6.i("context must not be null");
        throw null;
    }

    public static Bundle B0(Bundle bundle) {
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
            bundle.setClassLoader(f27.class.getClassLoader());
        }
    }

    public static f27 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new f27(context);
                }
            }
        }
        return f;
    }

    public static void d0(ng4 ng4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                ng4Var.b(str, "aqs.".concat(str2)).createNewFile();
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
        if (!((Boolean) new k23(0, s, l23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void w() {
        if (!((Boolean) new k23(0, s, l23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static bd3 y(lx6 lx6Var) {
        String uri;
        boolean z;
        boolean z2;
        dl4 dl4Var = new dl4((byte) 5);
        byte[] bArr = null;
        dl4Var.d = null;
        Uri uri2 = lx6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = lx6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        u4f.f(z);
        obj.b = dl4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        ct5 ct5Var = lx6Var.c;
        kt5 kt5Var = ct5Var.a;
        if (kt5Var == null) {
            kt5Var = ct5Var.c();
            ct5Var.a = kt5Var;
        }
        rhc n2 = kt5Var.n();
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
        int i = s61.a;
        lff lffVar = new lff((byte) 17);
        UUID uuid = lx6Var.a;
        uuid.getClass();
        boolean z4 = lx6Var.d;
        boolean z5 = lx6Var.e;
        int[] e2 = oye.e(lx6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            u4f.f(z2);
        }
        bd3 bd3Var = new bd3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, lffVar);
        byte[] bArr2 = lx6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        u4f.p(bd3Var.x.isEmpty());
        bd3Var.L = bArr;
        return bd3Var;
    }

    public final void A(int i) {
        ef9 V;
        int R = R(i);
        ((ti2) this.c).z(R);
        RecyclerView recyclerView = (RecyclerView) ((n59) this.b).b;
        View childAt = recyclerView.getChildAt(R);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, R);
    }

    public final void A0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            n59 n59Var = (n59) this.b;
            ef9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) n59Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = gpc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final void B(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (bu5.class.isAssignableFrom(cls)) {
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

    public final Object C(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (caf.b()) {
            try {
                caf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                bu5 bu5Var = (bu5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = bu5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            C(cls2, hashSet);
                        }
                    }
                }
                obj = bu5Var.b((Context) this.d);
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
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        jjb jjbVar;
        String str = (String) this.c;
        ns0 ns0Var = (ns0) this.d;
        long j3 = ns0Var.d;
        b32 b32Var = (b32) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof ct6) {
                    ufb l = ufb.l((ct6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    kjb D = kjb.D(ns0Var.a.getParentActivity(), ns0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (qh7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (jjbVar = D.n) != null && jjbVar.getParent() == null) {
                                ul.u3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = ul.q;
                            rectF.set(0.0f, ul.M(100.0f), point.x, ul.M(100.0f) + point.y);
                            D.H = ul.M(8.0f);
                            D.r.c();
                            xib xibVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            xibVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            ul.g2(D.b);
                            ufb ufbVar = D.L1;
                            if (ufbVar != null) {
                                D.d1.setText(ufbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new thb(D, (byte) 27));
                            D.b();
                        }
                    }
                    ul.f3(new yr0(b32Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final void D0(boolean z, float f2) {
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
    public final boolean E() {
        return false;
    }

    public final void E0() {
        boolean z;
        m27 m27Var = (m27) ((WeakReference) this.d).get();
        if (m27Var != null) {
            if (Looper.myLooper() == m27Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
        }
    }

    public final void F(uu2 uu2Var) {
        lc6 lc6Var;
        m27 m27Var = (m27) ((WeakReference) this.d).get();
        if (m27Var == null) {
            return;
        }
        E0();
        do {
            tu2 tu2Var = (tu2) uu2Var.c.poll();
            if (tu2Var == null) {
                uu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(uu2Var.a);
            atomicReference.set(tu2Var.run());
            lc6Var = (lc6) atomicReference.get();
        } while (lc6Var.isDone());
        lc6Var.b(new to1(this, m27Var, uu2Var, (byte) 26), tq3.a);
    }

    public final void G(final l17 l17Var) {
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).get(l17Var);
        if (uu2Var != null) {
            final tm8 tm8Var = uu2Var.g;
            uu2Var.g = tm8.b;
            uu2Var.c.add(new tu2(l17Var, tm8Var) {
                public final l17 b;

                @Override
                public final lc6 run() {
                    m27 m27Var = (m27) ((WeakReference) f27.this.d).get();
                    if (m27Var != null) {
                        m27Var.n(this.b);
                    }
                    return ms5.b;
                }
            });
            if (uu2Var.f) {
                return;
            }
            uu2Var.f = true;
            F(uu2Var);
        }
    }

    public final wt3 H(tx6 tx6Var) {
        bd3 bd3Var;
        tx6Var.b.getClass();
        lx6 lx6Var = tx6Var.b.c;
        if (lx6Var == null) {
            return wt3.u;
        }
        synchronized (this.b) {
            if (!lx6Var.equals((lx6) this.c)) {
                this.c = lx6Var;
                this.d = y(lx6Var);
            }
            bd3Var = (bd3) this.d;
            bd3Var.getClass();
        }
        return bd3Var;
    }

    public final java.lang.Object I(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.I(android.graphics.Bitmap):java.lang.Object");
    }

    @Override
    public final boolean I0() {
        return true;
    }

    public vk0 J() {
        int[] iArr;
        bn6 bn6Var = (bn6) this.b;
        int i = bn6Var.a;
        int i2 = bn6Var.b;
        vk0 vk0Var = new vk0(i, i2);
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
            byte[] b = bn6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = bn6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        vk0Var.c(i27, i25);
                    }
                }
            }
            return vk0Var;
        }
        throw it7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((n59) this.b).b).getChildAt(R(i));
    }

    public final int L() {
        return ((RecyclerView) ((n59) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final ys5 M() {
        E0();
        return ys5.q(((ht) this.b).values());
    }

    public final l17 N(Object obj) {
        E0();
        return (l17) ((ht) this.b).get(obj);
    }

    public final long O() {
        hd3 hd3Var = (hd3) this.d;
        if (hd3Var != null) {
            return hd3Var.d;
        }
        return -1L;
    }

    public final int R(int i) {
        ti2 ti2Var = (ti2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((n59) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int s2 = i - (i2 - ti2Var.s(i2));
                if (s2 == 0) {
                    while (ti2Var.x(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += s2;
            }
            return -1;
        }
        return -1;
    }

    public final zz0 S(l17 l17Var) {
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).get(l17Var);
        if (uu2Var != null) {
            return uu2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((n59) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((n59) this.b).b).getChildCount();
    }

    public final boolean V() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        n59 n59Var = (n59) this.b;
        ef9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) n59Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = gpc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = gpc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void X(defpackage.d93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.c39 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.X(d93, android.net.Uri, java.util.Map, long, long, c39):void");
    }

    public final boolean Y(l17 l17Var) {
        E0();
        if (((ht) this.c).get(l17Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        if (((df6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void a(Object obj, l17 l17Var, nga ngaVar, tm8 tm8Var) {
        ht htVar = (ht) this.c;
        E0();
        l17 N = N(obj);
        if (N == null) {
            ((ht) this.b).put(obj, l17Var);
            uzb uzbVar = uzb.a;
            x9c x9cVar = x9c.b;
            m27 m27Var = (m27) ((WeakReference) this.d).get();
            if (m27Var != null) {
                m27Var.t();
                in8 in8Var = m27Var.t;
                uzbVar = in8Var.T0();
                if (in8Var.m0(30)) {
                    x9cVar = in8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new kta(0);
            htVar.put(l17Var, new uu2(obj, obj2, ngaVar, tm8Var, uzbVar, x9cVar));
            return;
        }
        uu2 uu2Var = (uu2) htVar.get(N);
        uu2Var.getClass();
        uu2Var.d = ngaVar;
        uu2Var.e = tm8Var;
    }

    public final boolean a0(l17 l17Var, int i) {
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).get(l17Var);
        m27 m27Var = (m27) ((WeakReference) this.d).get();
        if (uu2Var != null && uu2Var.e.a(i) && m27Var != null) {
            m27Var.t();
            if (m27Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void b(ArrayList arrayList) {
        qd1 qd1Var = (qd1) this.c;
        if (qd1Var.getParent() == null) {
            ((ld1) this.d).b.i();
        } else {
            qd1Var.setSegments(arrayList);
        }
    }

    public final boolean b0(l17 l17Var, int i) {
        boolean z;
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).get(l17Var);
        if (uu2Var != null) {
            nga ngaVar = uu2Var.d;
            ngaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            u4f.e("Use contains(Command) for custom command", z);
            for (mga mgaVar : ngaVar.a) {
                if (mgaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c(long j, long j2, boolean z) {
        ((md1) this.b).h(j, j2, z);
    }

    public final boolean c0(l17 l17Var, mga mgaVar) {
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).get(l17Var);
        if (uu2Var != null) {
            kt5 kt5Var = uu2Var.d.a;
            mgaVar.getClass();
            if (kt5Var.contains(mgaVar) || wo2.i(mgaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d(l17 l17Var, int i, tu2 tu2Var) {
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).get(l17Var);
        if (uu2Var != null) {
            tm8 tm8Var = uu2Var.g;
            tm8Var.getClass();
            sm8 sm8Var = new sm8(tm8Var);
            sm8Var.a.b(i);
            uu2Var.g = sm8Var.b();
            uu2Var.c.add(tu2Var);
        }
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final void f() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            df6 df6Var = (df6) this.c;
            if (df6Var != null) {
                int i = df6Var.a;
                IOException iOException2 = df6Var.e;
                if (iOException2 != null && df6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void f0(ff6 ff6Var) {
        qg9 qg9Var = (qg9) this.b;
        df6 df6Var = (df6) this.c;
        if (df6Var != null) {
            df6Var.a(true);
        }
        if (ff6Var != null) {
            qg9Var.execute(new lw3(ff6Var, (byte) 24));
        }
        ka5 ka5Var = qg9Var.b;
        qg9Var.a.shutdown();
    }

    public final void g0(bk bkVar) {
        cn8 cn8Var = (cn8) ((HashMap) this.b).remove(bkVar);
        cn8Var.getClass();
        ie3 ie3Var = (ie3) ((je3) this.d).o.get(cn8Var);
        if (ie3Var != null) {
            synchronized (ie3Var) {
                ie3Var.d--;
            }
        }
    }

    @Override
    public final void h() {
        ld1 ld1Var = (ld1) this.d;
        kd1 kd1Var = ld1Var.a;
        md1 md1Var = ld1Var.c;
        if (md1Var != null) {
            md1Var.e();
            ld1Var.c = null;
        }
        qd1 qd1Var = (qd1) this.c;
        if (qd1Var.getParent() != null) {
            kd1Var.S(qd1Var);
        }
        new h41(kd1Var.k(), kd1Var.l()).Q(2131624012, 36, fg6.M0(2131744305, null)).k(true);
    }

    public final void i(kj2 kj2Var) {
        if (((hj2) this.b) == null) {
            this.b = new hj2();
        }
        for (int i = 0; i < kj2Var.b.size(); i++) {
            hj2 hj2Var = (hj2) this.b;
            jj2 h2 = kj2Var.h(i);
            hj2Var.h.put(h2.d, h2);
            hj2Var.g();
        }
    }

    public final void i0() {
        RecyclerView recyclerView;
        int i;
        ((ti2) this.c).A();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((n59) this.b).b;
            if (size < 0) {
                break;
            }
            ef9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = gpc.a;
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

    public final void j(int i, View view, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((n59) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((ti2) this.c).y(R, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, R);
        ef9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        ie9 ie9Var = recyclerView.x;
        if (ie9Var != null && V != null) {
            ie9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((re9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void j0(l17 l17Var) {
        ArrayList arrayList;
        E0();
        uu2 uu2Var = (uu2) ((ht) this.c).remove(l17Var);
        if (uu2Var != null) {
            ((ht) this.b).remove(uu2Var.a);
            zz0 zz0Var = uu2Var.b;
            synchronized (zz0Var.c) {
                zz0Var.b = true;
                arrayList = new ArrayList(((ht) zz0Var.d).values());
                ((ht) zz0Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((ofa) obj).o();
            }
            m27 m27Var = (m27) ((WeakReference) this.d).get();
            if (m27Var != null && !m27Var.i()) {
                dkc.X(m27Var.l, new ru2(m27Var, l17Var, (byte) 0));
            }
        }
    }

    public final void k0(kj2 kj2Var) {
        if (((hj2) this.b) != null) {
            for (int i = 0; i < kj2Var.b.size(); i++) {
                hj2 hj2Var = (hj2) this.b;
                hj2Var.h.remove(kj2Var.h(i).d);
                hj2Var.g();
            }
        }
    }

    public final void l(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((n59) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((ti2) this.c).y(R, z);
        if (z) {
            W(view);
        }
        ef9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, R, layoutParams);
    }

    public final wb0 m() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((mt8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new wb0((String) this.b, (byte[]) this.c, (mt8) this.d);
        }
        fpb.c("Missing required properties:".concat(str));
        return null;
    }

    public final void m0(boolean z) {
        ((s17) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw ez6.l(it);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    public final void n0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            i8d.i("Null backendName");
        }
    }

    @Override
    public final void o() {
        ((h52) this.c).f0.A();
    }

    @Override
    public final void p(android.view.View r13, defpackage.wb9 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.p(android.view.View, wb9, boolean, boolean):void");
    }

    public final void p0(r17 r17Var, Handler handler) {
        s17 s17Var = (s17) this.b;
        if (r17Var == null) {
            s17Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        s17Var.d(r17Var, handler);
    }

    @Override
    public final void q(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            h52 h52Var = (h52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            b32 b32Var = h52Var.d;
            if (!hashMap.isEmpty() && h52Var.f0 != null && !h52Var.W) {
                h52Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof ct6) {
                        ct6 ct6Var = (ct6) obj;
                        String str2 = ct6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = ct6Var.I;
                        }
                        obj2.e = ct6Var.c;
                        obj2.f = ct6Var.g;
                        obj2.k = ct6Var.s;
                        obj2.o = ct6Var.b;
                        CharSequence charSequence = ct6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = ct6Var.n;
                        obj2.j = ct6Var.r;
                        obj2.h = ct6Var.x;
                    }
                }
                xj.X(b32Var.N2, b32Var.k0(), arrayList2.size() + b32Var.f0(), new t42(h52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void q0(ej2 ej2Var) {
        kj2 kj2Var;
        kj2 kj2Var2 = (kj2) this.c;
        if (kj2Var2 != null && ((ej2) this.d) == null && ej2Var != null) {
            i(kj2Var2);
        }
        if (((ej2) this.d) != null && (kj2Var = (kj2) this.c) != null && ej2Var == null) {
            k0(kj2Var);
        }
        ej2 ej2Var2 = (ej2) this.d;
        if (ej2Var2 != null) {
            vg9 vg9Var = ej2Var2.a;
            r4f.e("Must be called from the main thread.");
            vg9Var.i.remove(ej2Var2);
        }
        if (ej2Var != null) {
            ej2Var.a.p(ej2Var);
            kj2 kj2Var3 = (kj2) this.c;
            if (kj2Var3 != null) {
                ej2Var.d = kj2Var3;
                ej2Var.g = 0;
                ej2Var.h = 0;
                ej2Var.p();
            }
        }
        this.d = ej2Var;
    }

    @Override
    public final boolean r() {
        return true;
    }

    public final void r0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        s17 s17Var = (s17) this.b;
        s17Var.h = mediaMetadataCompat;
        MediaSession mediaSession = s17Var.a;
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
    public final boolean s() {
        return false;
    }

    public final void s0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.s0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void t() {
        df6 df6Var = (df6) this.c;
        df6Var.getClass();
        df6Var.a(false);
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
                        Log.e("MediaSessionCompat", ez6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    eg6.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        s17 s17Var = (s17) this.b;
        MediaSession mediaSession = s17Var.a;
        s17Var.g = arrayList;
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
                queueItem = b27.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((ti2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void u0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.u0(int):void");
    }

    public final void v0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.v0(int):void");
    }

    public final void w0(ef6 ef6Var, bf6 bf6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        df6 df6Var = new df6(this, myLooper, ef6Var, bf6Var, i, SystemClock.elapsedRealtime());
        if (((df6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        u4f.p(z);
        this.c = df6Var;
        df6Var.b();
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final FileOutputStream x0() {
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
            pg.e(file, "Failed to create directory for ");
            return null;
        }
    }

    public final synchronized void z0() {
        ((je3) this.d).c.E();
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void k(Editable editable) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    public f27(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public f27(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public f27(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public f27(CastDevice castDevice, xuf xufVar) {
        this.a = (byte) 15;
        r4f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = xufVar;
    }

    public f27(lec lecVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = lecVar;
    }

    public f27(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new j23(executorService);
        this.c = new j23(executorService);
        Tasks.forResult(null);
        this.d = new j23(executorService2);
    }

    public f27(bn6 bn6Var) {
        this.a = (byte) 4;
        this.b = bn6Var;
        this.c = w;
        this.d = new int[32];
    }

    public f27() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public f27(n59 n59Var) {
        this.a = (byte) 21;
        this.b = n59Var;
        this.c = new ti2((byte) 0);
        this.d = new ArrayList();
    }

    public f27(ng4 ng4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ng4Var;
    }

    public f27(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public f27(m27 m27Var) {
        this.a = (byte) 25;
        this.b = new kta(0);
        this.c = new kta(0);
        this.d = new WeakReference(m27Var);
    }

    public f27(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public f27(byte[] bArr, lc6 lc6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = lc6Var;
    }

    public f27(by6 by6Var, lc6 lc6Var) {
        this.a = (byte) 12;
        this.b = by6Var.k;
        this.c = by6Var.n;
        this.d = lc6Var;
    }

    public f27(s30[] s30VarArr) {
        this.a = (byte) 27;
        ?? hg0Var = new hg0();
        hg0Var.m = 0;
        hg0Var.o = 0;
        hg0Var.p = 0;
        byte[] bArr = dkc.b;
        hg0Var.n = bArr;
        hg0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        o30 o30Var = o30.e;
        obj.d = o30Var;
        obj.e = o30Var;
        obj.f = o30Var;
        obj.g = o30Var;
        ByteBuffer byteBuffer = s30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        s30[] s30VarArr2 = new s30[s30VarArr.length + 2];
        this.b = s30VarArr2;
        System.arraycopy(s30VarArr, 0, s30VarArr2, 0, s30VarArr.length);
        this.c = hg0Var;
        this.d = obj;
        s30VarArr2[s30VarArr.length] = hg0Var;
        s30VarArr2[s30VarArr.length + 1] = obj;
    }

    public f27(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f27.<init>(java.lang.String):void");
    }

    public f27(v35 v35Var) {
        this.a = (byte) 6;
        this.b = v35Var;
        this.c = Choreographer.getInstance();
        this.d = new go(this, (byte) 0);
    }

    public f27(h52 h52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = h52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public f27(byte b) {
        this.a = b;
    }

    public f27(je3 je3Var, cn8 cn8Var) {
        this.a = (byte) 29;
        this.d = je3Var;
        this.b = new HashMap();
        this.c = cn8Var;
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
