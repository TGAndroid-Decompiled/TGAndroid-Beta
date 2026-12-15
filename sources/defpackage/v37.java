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
public class v37 implements jh6, v22, nhb, id9, xh8 {
    public static int e;
    public static volatile v37 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final j13 n = new j13((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final a33 s = new Object();
    public static final byte[] w = new byte[0];
    public static final eh6 x = new eh6(0, -9223372036854775807L);
    public static final eh6 y = new eh6(2, -9223372036854775807L);
    public static final eh6 E = new eh6(3, -9223372036854775807L);

    public v37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        i37 i37Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = erb.b;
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
                    i37Var = new i37(context, str);
                    this.b = i37Var;
                } else if (i3 >= 28) {
                    i37Var = new i37(context, str);
                    this.b = i37Var;
                } else {
                    i37Var = new i37(context, str);
                    this.b = i37Var;
                }
                i37 i37Var2 = i37Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                l0(new h37((byte) 1), new Handler(mainLooper));
                i37Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new xt4(context, i37Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            gi6.j("tag must not be null or empty");
            throw null;
        }
        gi6.j("context must not be null");
        throw null;
    }

    public static void D(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(v37.class.getClassLoader());
        }
    }

    public static v37 O(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new v37(context);
                }
            }
        }
        return f;
    }

    public static void c0(gh4 gh4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                gh4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void v() {
        if (!((Boolean) new z23(0, s, a33.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void w() {
        if (!((Boolean) new z23(0, s, a33.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static Bundle w0(Bundle bundle) {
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

    public static sd3 x(cz6 cz6Var) {
        String uri;
        boolean z;
        boolean z2;
        vl4 vl4Var = new vl4((byte) 5);
        byte[] bArr = null;
        vl4Var.d = null;
        Uri uri2 = cz6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = cz6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        k7f.f(z);
        obj.b = vl4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        cv5 cv5Var = cz6Var.c;
        kv5 kv5Var = cv5Var.a;
        if (kv5Var == null) {
            kv5Var = cv5Var.c();
            cv5Var.a = kv5Var;
        }
        bkc n2 = kv5Var.n();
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
        int i = a71.a;
        yhf yhfVar = new yhf((byte) 17);
        UUID uuid = cz6Var.a;
        uuid.getClass();
        boolean z4 = cz6Var.d;
        boolean z5 = cz6Var.e;
        int[] e2 = f1f.e(cz6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            k7f.f(z2);
        }
        sd3 sd3Var = new sd3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, yhfVar);
        byte[] bArr2 = cz6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        k7f.p(sd3Var.x.isEmpty());
        sd3Var.L = bArr;
        return sd3Var;
    }

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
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
                        if (bw5.class.isAssignableFrom(cls)) {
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
        if (wcf.b()) {
            try {
                wcf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                bw5 bw5Var = (bw5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = bw5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            C(cls2, hashSet);
                        }
                    }
                }
                obj = bw5Var.b((Context) this.d);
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
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        tlb tlbVar;
        String str = (String) this.c;
        ts0 ts0Var = (ts0) this.d;
        long j3 = ts0Var.d;
        b32 b32Var = (b32) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof tu6) {
                    dib l = dib.l((tu6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    ulb D = ulb.D(ts0Var.a.getParentActivity(), ts0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (lj7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (tlbVar = D.n) != null && tlbVar.getParent() == null) {
                                bm.v3(windowManager, D.n, layoutParams);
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
                            hlb hlbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            hlbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            bm.h2(D.b);
                            dib dibVar = D.L1;
                            if (dibVar != null) {
                                D.d1.setText(dibVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new dkb(D, (byte) 26));
                            D.b();
                        }
                    }
                    bm.g3(new es0(b32Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final void E(kv2 kv2Var) {
        ne6 ne6Var;
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var == null) {
            return;
        }
        y0();
        do {
            jv2 jv2Var = (jv2) kv2Var.c.poll();
            if (jv2Var == null) {
                kv2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            M(kv2Var.a);
            atomicReference.set(jv2Var.run());
            ne6Var = (ne6) atomicReference.get();
        } while (ne6Var.isDone());
        ne6Var.b(new ip1(this, d47Var, kv2Var, (byte) 24), lr3.a);
    }

    public final void F(final a37 a37Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            final to8 to8Var = kv2Var.g;
            kv2Var.g = to8.b;
            kv2Var.c.add(new jv2(a37Var, to8Var) {
                public final a37 b;

                @Override
                public final ne6 run() {
                    d47 d47Var = (d47) ((WeakReference) v37.this.d).get();
                    if (d47Var != null) {
                        d47Var.n(this.b);
                    }
                    return mu5.b;
                }
            });
            if (kv2Var.f) {
                return;
            }
            kv2Var.f = true;
            E(kv2Var);
        }
    }

    public final ou3 G(kz6 kz6Var) {
        sd3 sd3Var;
        kz6Var.b.getClass();
        cz6 cz6Var = kz6Var.b.c;
        if (cz6Var == null) {
            return ou3.u;
        }
        synchronized (this.b) {
            if (!cz6Var.equals((cz6) this.c)) {
                this.c = cz6Var;
                this.d = x(cz6Var);
            }
            sd3Var = (sd3) this.d;
            sd3Var.getClass();
        }
        return sd3Var;
    }

    public final java.lang.Object H(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.H(android.graphics.Bitmap):java.lang.Object");
    }

    public bl0 I() {
        int[] iArr;
        ep6 ep6Var = (ep6) this.b;
        int i = ep6Var.a;
        int i2 = ep6Var.b;
        bl0 bl0Var = new bl0(i, i2);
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
            byte[] b = ep6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = ep6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        bl0Var.c(i27, i25);
                    }
                }
            }
            return bl0Var;
        }
        throw av7.a();
    }

    public final View J(int i) {
        return ((RecyclerView) ((kx8) this.b).b).getChildAt(P(i));
    }

    public final int K() {
        return ((RecyclerView) ((kx8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final yu5 L() {
        y0();
        return yu5.q(((pt) this.b).values());
    }

    public final a37 M(Object obj) {
        y0();
        return (a37) ((pt) this.b).get(obj);
    }

    public final long N() {
        yd3 yd3Var = (yd3) this.d;
        if (yd3Var != null) {
            return yd3Var.d;
        }
        return -1L;
    }

    public final int P(int i) {
        jj2 jj2Var = (jj2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((kx8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int r2 = i - (i2 - jj2Var.r(i2));
                if (r2 == 0) {
                    while (jj2Var.v(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += r2;
            }
            return -1;
        }
        return -1;
    }

    public final e01 Q(a37 a37Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            return kv2Var.b;
        }
        return null;
    }

    public final View R(int i) {
        return ((RecyclerView) ((kx8) this.b).b).getChildAt(i);
    }

    public final int S() {
        return ((RecyclerView) ((kx8) this.b).b).getChildCount();
    }

    public final boolean T() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void U(View view) {
        ((ArrayList) this.d).add(view);
        kx8 kx8Var = (kx8) this.b;
        eh9 W = RecyclerView.W(view);
        if (W != null) {
            View view2 = W.a;
            RecyclerView recyclerView = (RecyclerView) kx8Var.b;
            int i = W.s;
            if (i != -1) {
                W.r = i;
            } else {
                WeakHashMap weakHashMap = rrc.a;
                W.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.f0()) {
                W.s = 4;
                recyclerView.L0.add(W);
                return;
            }
            WeakHashMap weakHashMap2 = rrc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    @Override
    public final boolean U1() {
        return true;
    }

    @Override
    public final boolean V() {
        return false;
    }

    public final void W(defpackage.u93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.h59 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.W(u93, android.net.Uri, java.util.Map, long, long, h59):void");
    }

    public final boolean X(a37 a37Var) {
        y0();
        if (((pt) this.c).get(a37Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        if (((fh6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z(a37 a37Var, int i) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (kv2Var != null && kv2Var.e.a(i) && d47Var != null) {
            d47Var.t();
            if (d47Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        yd1 yd1Var = (yd1) this.c;
        if (yd1Var.getParent() == null) {
            ((td1) this.d).b.o();
        } else {
            yd1Var.setSegments(arrayList);
        }
    }

    public final boolean a0(a37 a37Var, int i) {
        boolean z;
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            nia niaVar = kv2Var.d;
            niaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            k7f.e("Use contains(Command) for custom command", z);
            for (mia miaVar : niaVar.a) {
                if (miaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void b() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            fh6 fh6Var = (fh6) this.c;
            if (fh6Var != null) {
                int i = fh6Var.a;
                IOException iOException2 = fh6Var.e;
                if (iOException2 != null && fh6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final boolean b0(a37 a37Var, mia miaVar) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            kv5 kv5Var = kv2Var.d.a;
            miaVar.getClass();
            if (kv5Var.contains(miaVar) || np2.i(miaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(long j, long j2, boolean z) {
        ((ud1) this.b).i(j, j2, z);
    }

    public final void d(Object obj, a37 a37Var, nia niaVar, to8 to8Var) {
        pt ptVar = (pt) this.c;
        y0();
        a37 M = M(obj);
        if (M == null) {
            ((pt) this.b).put(obj, a37Var);
            h2c h2cVar = h2c.a;
            lcc lccVar = lcc.b;
            d47 d47Var = (d47) ((WeakReference) this.d).get();
            if (d47Var != null) {
                d47Var.t();
                ip8 ip8Var = d47Var.t;
                h2cVar = ip8Var.T0();
                if (ip8Var.m0(30)) {
                    lccVar = ip8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new lva(0);
            ptVar.put(a37Var, new kv2(obj, obj2, niaVar, to8Var, h2cVar, lccVar));
            return;
        }
        kv2 kv2Var = (kv2) ptVar.get(M);
        kv2Var.getClass();
        kv2Var.d = niaVar;
        kv2Var.e = to8Var;
    }

    public final void d0(hh6 hh6Var) {
        qi9 qi9Var = (qi9) this.b;
        fh6 fh6Var = (fh6) this.c;
        if (fh6Var != null) {
            fh6Var.a(true);
        }
        if (hh6Var != null) {
            qi9Var.execute(new dx3(hh6Var, (byte) 24));
        }
        g95 g95Var = qi9Var.b;
        qi9Var.a.shutdown();
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(hk hkVar) {
        cp8 cp8Var = (cp8) ((HashMap) this.b).remove(hkVar);
        cp8Var.getClass();
        ze3 ze3Var = (ze3) ((af3) this.d).o.get(cp8Var);
        if (ze3Var != null) {
            synchronized (ze3Var) {
                ze3Var.d--;
            }
        }
    }

    @Override
    public final void f() {
        td1 td1Var = (td1) this.d;
        sd1 sd1Var = td1Var.a;
        ud1 ud1Var = td1Var.c;
        if (ud1Var != null) {
            ud1Var.e();
            td1Var.c = null;
        }
        yd1 yd1Var = (yd1) this.c;
        if (yd1Var.getParent() != null) {
            sd1Var.g0(yd1Var);
        }
        new m41(sd1Var.o(), sd1Var.q()).Q(2131624012, 36, hi6.M0(2131744266, null)).k(true);
    }

    public final void f0() {
        RecyclerView recyclerView;
        int i;
        ((jj2) this.c).z();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((kx8) this.b).b;
            if (size < 0) {
                break;
            }
            eh9 W = RecyclerView.W((View) arrayList.get(size));
            if (W != null) {
                int i2 = W.r;
                if (recyclerView.f0()) {
                    W.s = i2;
                    recyclerView.L0.add(W);
                } else {
                    View view = W.a;
                    WeakHashMap weakHashMap = rrc.a;
                    view.setImportantForAccessibility(i2);
                }
                W.r = 0;
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            recyclerView.t(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
    }

    public final void g(a37 a37Var, int i, jv2 jv2Var) {
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).get(a37Var);
        if (kv2Var != null) {
            to8 to8Var = kv2Var.g;
            to8Var.getClass();
            so8 so8Var = new so8(to8Var);
            so8Var.a.b(i);
            kv2Var.g = so8Var.b();
            kv2Var.c.add(jv2Var);
        }
    }

    public final void g0(a37 a37Var) {
        ArrayList arrayList;
        y0();
        kv2 kv2Var = (kv2) ((pt) this.c).remove(a37Var);
        if (kv2Var != null) {
            ((pt) this.b).remove(kv2Var.a);
            e01 e01Var = kv2Var.b;
            synchronized (e01Var.c) {
                e01Var.b = true;
                arrayList = new ArrayList(((pt) e01Var.d).values());
                ((pt) e01Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jha) obj).o();
            }
            d47 d47Var = (d47) ((WeakReference) this.d).get();
            if (d47Var != null && !d47Var.i()) {
                nmc.X(d47Var.l, new hv2(d47Var, a37Var, (byte) 0));
            }
        }
    }

    public final void h0(ak2 ak2Var) {
        if (((xj2) this.b) != null) {
            for (int i = 0; i < ak2Var.a.size(); i++) {
                xj2 xj2Var = (xj2) this.b;
                xj2Var.h.remove(ak2Var.e(i).d);
                xj2Var.g();
            }
        }
    }

    @Override
    public final void j() {
        ((h52) this.c).f0.A();
    }

    public final void j0(boolean z) {
        ((i37) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw d37.l(it);
    }

    public final void k(ak2 ak2Var) {
        if (((xj2) this.b) == null) {
            this.b = new xj2();
        }
        for (int i = 0; i < ak2Var.a.size(); i++) {
            xj2 xj2Var = (xj2) this.b;
            zj2 e2 = ak2Var.e(i);
            xj2Var.h.put(e2.d, e2);
            xj2Var.g();
        }
    }

    public final void k0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            xad.f("Null backendName");
        }
    }

    @Override
    public final void l(int i, boolean z, boolean z2) {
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
                    if (obj instanceof tu6) {
                        tu6 tu6Var = (tu6) obj;
                        String str2 = tu6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = tu6Var.I;
                        }
                        obj2.e = tu6Var.c;
                        obj2.f = tu6Var.g;
                        obj2.k = tu6Var.s;
                        obj2.o = tu6Var.b;
                        CharSequence charSequence = tu6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = tu6Var.n;
                        obj2.j = tu6Var.r;
                        obj2.h = tu6Var.x;
                    }
                }
                dk.X(b32Var.N2, b32Var.k0(), arrayList2.size() + b32Var.f0(), new t42(h52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void l0(h37 h37Var, Handler handler) {
        i37 i37Var = (i37) this.b;
        if (h37Var == null) {
            i37Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        i37Var.d(h37Var, handler);
    }

    @Override
    public final void m(View view, xd9 xd9Var, boolean z, boolean z2) {
        yd9 yd9Var;
        float f2;
        float f3;
        boolean z3;
        gw1 gw1Var = (gw1) this.d;
        rg0 K6 = gw1Var.K6(((ab7) this.b).f1(), true);
        vd9 vd9Var = null;
        if (K6 instanceof yd2) {
            yd9Var = ((yd2) K6).O;
        } else if (K6 instanceof lm1) {
            yd9Var = ((lm1) K6).a0;
        } else {
            yd9Var = null;
        }
        if (yd9Var != null) {
            vd9Var = yd9Var.k(xd9Var);
        }
        if (vd9Var != null) {
            f3 = (vd9Var.A / 2.0f) + yd9Var.c + vd9Var.x;
            f2 = (vd9Var.z / 2.0f) + yd9Var.b + vd9Var.w;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
        }
        if (xd9Var != null && xd9Var.a) {
            z3 = true;
        } else {
            z3 = z;
        }
        gw1Var.tb(K6, (ab7) this.b, (jd9) this.c, view, f2, f3, xd9Var, false, z3, z2, false);
    }

    public final void m0(uj2 uj2Var) {
        ak2 ak2Var;
        ak2 ak2Var2 = (ak2) this.c;
        if (ak2Var2 != null && ((uj2) this.d) == null && uj2Var != null) {
            k(ak2Var2);
        }
        if (((uj2) this.d) != null && (ak2Var = (ak2) this.c) != null && uj2Var == null) {
            h0(ak2Var);
        }
        uj2 uj2Var2 = (uj2) this.d;
        if (uj2Var2 != null) {
            ui9 ui9Var = uj2Var2.a;
            j7f.e("Must be called from the main thread.");
            ui9Var.i.remove(uj2Var2);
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
    public final boolean n() {
        return true;
    }

    public final void n0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        i37 i37Var = (i37) this.b;
        i37Var.h = mediaMetadataCompat;
        MediaSession mediaSession = i37Var.a;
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
    public final boolean o() {
        return false;
    }

    public final void o0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.o0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final void p(int i, View view, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((kx8) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((jj2) this.c).w(P, z);
        if (z) {
            U(view);
        }
        recyclerView.addView(view, P);
        eh9 W = RecyclerView.W(view);
        recyclerView.j0(view);
        ig9 ig9Var = recyclerView.x;
        if (ig9Var != null && W != null) {
            ig9Var.y(W);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((rg9) recyclerView.Q.get(size)).c(view);
            }
        }
    }

    public final void p0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", d37.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    gi6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        i37 i37Var = (i37) this.b;
        MediaSession mediaSession = i37Var.a;
        i37Var.g = arrayList;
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
                queueItem = r37.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void q(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int P;
        RecyclerView recyclerView = (RecyclerView) ((kx8) this.b).b;
        if (i < 0) {
            P = recyclerView.getChildCount();
        } else {
            P = P(i);
        }
        ((jj2) this.c).w(P, z);
        if (z) {
            U(view);
        }
        eh9 W = RecyclerView.W(view);
        if (W != null) {
            if (!W.l() && !W.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + W + recyclerView.E());
            }
            W.l &= -257;
        }
        RecyclerView.c(recyclerView, view, P, layoutParams);
    }

    public final void q0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.q0(int):void");
    }

    public final cc0 r() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((mv8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new cc0((String) this.b, (byte[]) this.c, (mv8) this.d);
        }
        prb.b("Missing required properties:".concat(str));
        return null;
    }

    public final void r0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.r0(int):void");
    }

    public final void s() {
        fh6 fh6Var = (fh6) this.c;
        fh6Var.getClass();
        fh6Var.a(false);
    }

    public final void s0(gh6 gh6Var, dh6 dh6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        fh6 fh6Var = new fh6(this, myLooper, gh6Var, dh6Var, i, SystemClock.elapsedRealtime());
        if (((fh6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        this.c = fh6Var;
        fh6Var.b();
    }

    public final FileOutputStream t0() {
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
            vg.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((jj2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final synchronized void u0() {
        ((af3) this.d).c.E();
    }

    public final void v0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            kx8 kx8Var = (kx8) this.b;
            eh9 W = RecyclerView.W(view);
            if (W != null) {
                RecyclerView recyclerView = (RecyclerView) kx8Var.b;
                int i = W.r;
                if (recyclerView.f0()) {
                    W.s = i;
                    recyclerView.L0.add(W);
                } else {
                    View view2 = W.a;
                    WeakHashMap weakHashMap = rrc.a;
                    view2.setImportantForAccessibility(i);
                }
                W.r = 0;
            }
        }
    }

    public final void x0(boolean z, float f2) {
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
    public final boolean y() {
        return false;
    }

    public final void y0() {
        boolean z;
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var != null) {
            if (Looper.myLooper() == d47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
        }
    }

    public final void z(int i) {
        eh9 W;
        int P = P(i);
        ((jj2) this.c).x(P);
        RecyclerView recyclerView = (RecyclerView) ((kx8) this.b).b;
        View childAt = recyclerView.getChildAt(P);
        if (childAt != null && (W = RecyclerView.W(childAt)) != null) {
            if (W.l() && !W.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + W + recyclerView.E());
            }
            W.a(256);
        }
        RecyclerView.d(recyclerView, P);
    }

    @Override
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final void i(Editable editable) {
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    public v37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public v37(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public v37(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public v37(CastDevice castDevice, kxf kxfVar) {
        this.a = (byte) 15;
        j7f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = kxfVar;
    }

    public v37(nfc nfcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = nfcVar;
    }

    public v37(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new y23(executorService);
        this.c = new y23(executorService);
        Tasks.forResult(null);
        this.d = new y23(executorService2);
    }

    public v37(ep6 ep6Var) {
        this.a = (byte) 4;
        this.b = ep6Var;
        this.c = w;
        this.d = new int[32];
    }

    public v37() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public v37(kx8 kx8Var) {
        this.a = (byte) 21;
        this.b = kx8Var;
        this.c = new jj2((byte) 0);
        this.d = new ArrayList();
    }

    public v37(gh4 gh4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = gh4Var;
    }

    public v37(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public v37(d47 d47Var) {
        this.a = (byte) 25;
        this.b = new lva(0);
        this.c = new lva(0);
        this.d = new WeakReference(d47Var);
    }

    public v37(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public v37(byte[] bArr, ne6 ne6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = ne6Var;
    }

    public v37(sz6 sz6Var, ne6 ne6Var) {
        this.a = (byte) 12;
        this.b = sz6Var.k;
        this.c = sz6Var.n;
        this.d = ne6Var;
    }

    public v37(w30[] w30VarArr) {
        this.a = (byte) 27;
        ?? ng0Var = new ng0();
        ng0Var.m = 0;
        ng0Var.o = 0;
        ng0Var.p = 0;
        byte[] bArr = nmc.b;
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

    public v37(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v37.<init>(java.lang.String):void");
    }

    public v37(pv2 pv2Var) {
        this.a = (byte) 6;
        this.b = pv2Var;
        this.c = Choreographer.getInstance();
        this.d = new oo(this, (byte) 0);
    }

    public v37(h52 h52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = h52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public v37(byte b) {
        this.a = b;
    }

    public v37(af3 af3Var, cp8 cp8Var) {
        this.a = (byte) 29;
        this.d = af3Var;
        this.b = new HashMap();
        this.c = cp8Var;
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void t(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
