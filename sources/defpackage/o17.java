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
public class o17 implements re6, q22, gdb, q99, ie8 {
    public static int e;
    public static volatile o17 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final p03 n = new p03((byte) 0);
    public static final ta r = new ta((byte) 29);
    public static final g23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final me6 x = new me6(0, -9223372036854775807L);
    public static final me6 y = new me6(2, -9223372036854775807L);
    public static final me6 E = new me6(3, -9223372036854775807L);

    public o17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        b17 b17Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = zmb.b;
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
                    b17Var = new b17(context, str);
                    this.b = b17Var;
                } else if (i3 >= 28) {
                    b17Var = new b17(context, str);
                    this.b = b17Var;
                } else {
                    b17Var = new b17(context, str);
                    this.b = b17Var;
                }
                b17 b17Var2 = b17Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                q0(new a17((byte) 1), new Handler(mainLooper));
                b17Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new tp4(context, b17Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            of6.i("tag must not be null or empty");
            throw null;
        }
        of6.i("context must not be null");
        throw null;
    }

    public static vc3 A(uw6 uw6Var) {
        String uri;
        boolean z;
        boolean z2;
        qk4 qk4Var = new qk4((byte) 5);
        byte[] bArr = null;
        qk4Var.d = null;
        Uri uri2 = uw6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = uw6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        w2f.f(z);
        obj.b = qk4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        ns5 ns5Var = uw6Var.c;
        vs5 vs5Var = ns5Var.a;
        if (vs5Var == null) {
            vs5Var = ns5Var.c();
            ns5Var.a = vs5Var;
        }
        vfc n2 = vs5Var.n();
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
        int i = m61.a;
        rdf rdfVar = new rdf((byte) 17);
        UUID uuid = uw6Var.a;
        uuid.getClass();
        boolean z4 = uw6Var.d;
        boolean z5 = uw6Var.e;
        int[] e2 = uwe.e(uw6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            w2f.f(z2);
        }
        vc3 vc3Var = new vc3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, rdfVar);
        byte[] bArr2 = uw6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        w2f.p(vc3Var.x.isEmpty());
        vc3Var.L = bArr;
        return vc3Var;
    }

    public static Bundle D0(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        E(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    public static void E(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(o17.class.getClassLoader());
        }
    }

    public static o17 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new o17(context);
                }
            }
        }
        return f;
    }

    public static void g0(zf4 zf4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                zf4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void y() {
        if (!((Boolean) new f23(0, s, g23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void z() {
        if (!((Boolean) new f23(0, s, g23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public final FileOutputStream A0() {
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
            ig.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void B(int i) {
        pd9 V;
        int Q = Q(i);
        ((oi2) this.c).A(Q);
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        View childAt = recyclerView.getChildAt(Q);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, Q);
    }

    public final synchronized void B0() {
        ((de3) this.d).c.E();
    }

    public final void C(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(2131689503);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (mt5.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    D((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    public final void C0(View view) {
        if (((ArrayList) this.d).remove(view)) {
            gw8 gw8Var = (gw8) this.b;
            pd9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) gw8Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = knc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (d8f.b()) {
            try {
                d8f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                mt5 mt5Var = (mt5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = mt5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = mt5Var.b((Context) this.d);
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

    public final void E0(boolean z, float f2) {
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

    public final void F(pu2 pu2Var) {
        vb6 vb6Var;
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (v17Var == null) {
            return;
        }
        F0();
        do {
            ou2 ou2Var = (ou2) pu2Var.c.poll();
            if (ou2Var == null) {
                pu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(pu2Var.a);
            atomicReference.set(ou2Var.run());
            vb6Var = (vb6) atomicReference.get();
        } while (vb6Var.isDone());
        vb6Var.b(new po1(this, v17Var, pu2Var, (byte) 26), nq3.a);
    }

    public final void F0() {
        boolean z;
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (v17Var != null) {
            if (Looper.myLooper() == v17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
        }
    }

    public final void G(final u07 u07Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            final fl8 fl8Var = pu2Var.g;
            pu2Var.g = fl8.b;
            pu2Var.c.add(new ou2(u07Var, fl8Var) {
                public final u07 b;

                @Override
                public final vb6 run() {
                    v17 v17Var = (v17) ((WeakReference) o17.this.d).get();
                    if (v17Var != null) {
                        v17Var.n(this.b);
                    }
                    return xr5.b;
                }
            });
            if (pu2Var.f) {
                return;
            }
            pu2Var.f = true;
            F(pu2Var);
        }
    }

    public final qt3 H(cx6 cx6Var) {
        vc3 vc3Var;
        cx6Var.b.getClass();
        uw6 uw6Var = cx6Var.b.c;
        if (uw6Var == null) {
            return qt3.u;
        }
        synchronized (this.b) {
            if (!uw6Var.equals((uw6) this.c)) {
                this.c = uw6Var;
                this.d = A(uw6Var);
            }
            vc3Var = (vc3) this.d;
            vc3Var.getClass();
        }
        return vc3Var;
    }

    public final java.lang.Object I(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.I(android.graphics.Bitmap):java.lang.Object");
    }

    public pk0 J() {
        int[] iArr;
        lm6 lm6Var = (lm6) this.b;
        int i = lm6Var.a;
        int i2 = lm6Var.b;
        pk0 pk0Var = new pk0(i, i2);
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
            byte[] b = lm6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = lm6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        pk0Var.c(i27, i25);
                    }
                }
            }
            return pk0Var;
        }
        throw or7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((gw8) this.b).b).getChildAt(Q(i));
    }

    public final int L() {
        return ((RecyclerView) ((gw8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final js5 M() {
        F0();
        return js5.q(((bt) this.b).values());
    }

    public final u07 N(Object obj) {
        F0();
        return (u07) ((bt) this.b).get(obj);
    }

    public final long O() {
        bd3 bd3Var = (bd3) this.d;
        if (bd3Var != null) {
            return bd3Var.d;
        }
        return -1L;
    }

    public final int Q(int i) {
        oi2 oi2Var = (oi2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((gw8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int t = i - (i2 - oi2Var.t(i2));
                if (t == 0) {
                    while (oi2Var.y(i2)) {
                        i2++;
                    }
                    return i2;
                }
                i2 += t;
            }
            return -1;
        }
        return -1;
    }

    public final tz0 S(u07 u07Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            return pu2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((gw8) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((gw8) this.b).b).getChildCount();
    }

    public final boolean V() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        gw8 gw8Var = (gw8) this.b;
        pd9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) gw8Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = knc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = knc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void X(defpackage.y83 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.m19 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.X(y83, android.net.Uri, java.util.Map, long, long, m19):void");
    }

    public final boolean Y(u07 u07Var) {
        F0();
        if (((bt) this.c).get(u07Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        if (((ne6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void a(Object obj, u07 u07Var, vea veaVar, fl8 fl8Var) {
        bt btVar = (bt) this.c;
        F0();
        u07 N = N(obj);
        if (N == null) {
            ((bt) this.b).put(obj, u07Var);
            xxb xxbVar = xxb.a;
            d8c d8cVar = d8c.b;
            v17 v17Var = (v17) ((WeakReference) this.d).get();
            if (v17Var != null) {
                v17Var.t();
                ul8 ul8Var = v17Var.t;
                xxbVar = ul8Var.T0();
                if (ul8Var.m0(30)) {
                    d8cVar = ul8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new lra(0);
            btVar.put(u07Var, new pu2(obj, obj2, veaVar, fl8Var, xxbVar, d8cVar));
            return;
        }
        pu2 pu2Var = (pu2) btVar.get(N);
        pu2Var.getClass();
        pu2Var.d = veaVar;
        pu2Var.e = fl8Var;
    }

    public final boolean a0(u07 u07Var, int i) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        v17 v17Var = (v17) ((WeakReference) this.d).get();
        if (pu2Var != null && pu2Var.e.a(i) && v17Var != null) {
            v17Var.t();
            if (v17Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(ArrayList arrayList) {
        kd1 kd1Var = (kd1) this.c;
        if (kd1Var.getParent() == null) {
            ((fd1) this.d).b.i();
        } else {
            kd1Var.setSegments(arrayList);
        }
    }

    public final boolean c0(u07 u07Var, int i) {
        boolean z;
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            vea veaVar = pu2Var.d;
            veaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            w2f.e("Use contains(Command) for custom command", z);
            for (uea ueaVar : veaVar.a) {
                if (ueaVar.a == i) {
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

    public final boolean d0(u07 u07Var, uea ueaVar) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            vs5 vs5Var = pu2Var.d.a;
            ueaVar.getClass();
            if (vs5Var.contains(ueaVar) || ro2.i(ueaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(long j, long j2, boolean z) {
        ((gd1) this.b).h(j, j2, z);
    }

    public final void f(u07 u07Var, int i, ou2 ou2Var) {
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).get(u07Var);
        if (pu2Var != null) {
            fl8 fl8Var = pu2Var.g;
            fl8Var.getClass();
            el8 el8Var = new el8(fl8Var);
            el8Var.a.b(i);
            pu2Var.g = el8Var.b();
            pu2Var.c.add(ou2Var);
        }
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            ne6 ne6Var = (ne6) this.c;
            if (ne6Var != null) {
                int i = ne6Var.a;
                IOException iOException2 = ne6Var.e;
                if (iOException2 != null && ne6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    @Override
    public final void h() {
        fd1 fd1Var = (fd1) this.d;
        ed1 ed1Var = fd1Var.a;
        gd1 gd1Var = fd1Var.c;
        if (gd1Var != null) {
            gd1Var.e();
            fd1Var.c = null;
        }
        kd1 kd1Var = (kd1) this.c;
        if (kd1Var.getParent() != null) {
            ed1Var.N(kd1Var);
        }
        new b41(ed1Var.k(), ed1Var.l()).Q(2131624012, 36, pf6.M0(2131744349, null)).k(true);
    }

    public final void h0(pe6 pe6Var) {
        bf9 bf9Var = (bf9) this.b;
        ne6 ne6Var = (ne6) this.c;
        if (ne6Var != null) {
            ne6Var.a(true);
        }
        if (pe6Var != null) {
            bf9Var.execute(new fw3(pe6Var, (byte) 24));
        }
        v95 v95Var = bf9Var.b;
        bf9Var.a.shutdown();
    }

    public final void i(fj2 fj2Var) {
        if (((cj2) this.b) == null) {
            this.b = new cj2();
        }
        for (int i = 0; i < fj2Var.b.size(); i++) {
            cj2 cj2Var = (cj2) this.b;
            ej2 h2 = fj2Var.h(i);
            cj2Var.h.put(h2.d, h2);
            cj2Var.g();
        }
    }

    public final void i0(uj ujVar) {
        ol8 ol8Var = (ol8) ((HashMap) this.b).remove(ujVar);
        ol8Var.getClass();
        ce3 ce3Var = (ce3) ((de3) this.d).o.get(ol8Var);
        if (ce3Var != null) {
            synchronized (ce3Var) {
                ce3Var.d--;
            }
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((oi2) this.c).C();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((gw8) this.b).b;
            if (size < 0) {
                break;
            }
            pd9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = knc.a;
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
    public final void k(android.view.View r13, defpackage.fa9 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.k(android.view.View, fa9, boolean, boolean):void");
    }

    public final void k0(u07 u07Var) {
        ArrayList arrayList;
        F0();
        pu2 pu2Var = (pu2) ((bt) this.c).remove(u07Var);
        if (pu2Var != null) {
            ((bt) this.b).remove(pu2Var.a);
            tz0 tz0Var = pu2Var.b;
            synchronized (tz0Var.c) {
                tz0Var.b = true;
                arrayList = new ArrayList(((bt) tz0Var.d).values());
                ((bt) tz0Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wda) obj).o();
            }
            v17 v17Var = (v17) ((WeakReference) this.d).get();
            if (v17Var != null && !v17Var.i()) {
                hic.X(v17Var.l, new mu2(v17Var, u07Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(fj2 fj2Var) {
        if (((cj2) this.b) != null) {
            for (int i = 0; i < fj2Var.b.size(); i++) {
                cj2 cj2Var = (cj2) this.b;
                cj2Var.h.remove(fj2Var.h(i).d);
                cj2Var.g();
            }
        }
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    public final void n0(boolean z) {
        ((b17) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw ny6.l(it);
    }

    public final void o(int i, View view, boolean z) {
        int Q;
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        if (i < 0) {
            Q = recyclerView.getChildCount();
        } else {
            Q = Q(i);
        }
        ((oi2) this.c).z(Q, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, Q);
        pd9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        sc9 sc9Var = recyclerView.x;
        if (sc9Var != null && V != null) {
            sc9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((cd9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            h7d.j("Null backendName");
        }
    }

    @Override
    public final void q() {
        ((c52) this.c).f0.z();
    }

    public final void q0(a17 a17Var, Handler handler) {
        b17 b17Var = (b17) this.b;
        if (a17Var == null) {
            b17Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        b17Var.d(a17Var, handler);
    }

    public final void r0(zi2 zi2Var) {
        fj2 fj2Var;
        fj2 fj2Var2 = (fj2) this.c;
        if (fj2Var2 != null && ((zi2) this.d) == null && zi2Var != null) {
            i(fj2Var2);
        }
        if (((zi2) this.d) != null && (fj2Var = (fj2) this.c) != null && zi2Var == null) {
            l0(fj2Var);
        }
        zi2 zi2Var2 = (zi2) this.d;
        if (zi2Var2 != null) {
            ff9 ff9Var = zi2Var2.a;
            v2f.e("Must be called from the main thread.");
            ff9Var.i.remove(zi2Var2);
        }
        if (zi2Var != null) {
            zi2Var.a.p(zi2Var);
            fj2 fj2Var3 = (fj2) this.c;
            if (fj2Var3 != null) {
                zi2Var.d = fj2Var3;
                zi2Var.g = 0;
                zi2Var.h = 0;
                zi2Var.p();
            }
        }
        this.d = zi2Var;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            c52 c52Var = (c52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            w22 w22Var = c52Var.d;
            if (!hashMap.isEmpty() && c52Var.f0 != null && !c52Var.W) {
                c52Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof ls6) {
                        ls6 ls6Var = (ls6) obj;
                        String str2 = ls6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = ls6Var.I;
                        }
                        obj2.e = ls6Var.c;
                        obj2.f = ls6Var.g;
                        obj2.k = ls6Var.s;
                        obj2.o = ls6Var.b;
                        CharSequence charSequence = ls6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = ls6Var.n;
                        obj2.j = ls6Var.r;
                        obj2.h = ls6Var.x;
                    }
                }
                qj.X(w22Var.N2, w22Var.k0(), arrayList2.size() + w22Var.f0(), new o42(c52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        b17 b17Var = (b17) this.b;
        b17Var.h = mediaMetadataCompat;
        MediaSession mediaSession = b17Var.a;
        if (mediaMetadataCompat.b == null) {
            Parcel obtain = Parcel.obtain();
            mediaMetadataCompat.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            mediaMetadataCompat.b = (MediaMetadata) MediaMetadata.CREATOR.createFromParcel(obtain);
            obtain.recycle();
        }
        mediaSession.setMetadata(mediaMetadataCompat.b);
    }

    public final void t(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int Q;
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        if (i < 0) {
            Q = recyclerView.getChildCount();
        } else {
            Q = Q(i);
        }
        ((oi2) this.c).z(Q, z);
        if (z) {
            W(view);
        }
        pd9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, Q, layoutParams);
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        nhb nhbVar;
        String str = (String) this.c;
        hs0 hs0Var = (hs0) this.d;
        long j3 = hs0Var.d;
        w22 w22Var = (w22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof ls6) {
                    wdb l = wdb.l((ls6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    ohb D = ohb.D(hs0Var.a.getParentActivity(), hs0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (zg7.s1(i5).w2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (nhbVar = D.n) != null && nhbVar.getParent() == null) {
                                ol.t3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = ol.q;
                            rectF.set(0.0f, ol.M(100.0f), point.x, ol.M(100.0f) + point.y);
                            D.H = ol.M(8.0f);
                            D.r.c();
                            bhb bhbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            bhbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            ol.f2(D.b);
                            wdb wdbVar = D.L1;
                            if (wdbVar != null) {
                                D.d1.setText(wdbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new xfb(D, (byte) 27));
                            D.b();
                        }
                    }
                    ol.e3(new sr0(w22Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((oi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    public final void u0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final qb0 v() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((wr8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new qb0((String) this.b, (byte[]) this.c, (wr8) this.d);
        }
        knb.g("Missing required properties:".concat(str));
        return null;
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
                        Log.e("MediaSessionCompat", ny6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    of6.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        b17 b17Var = (b17) this.b;
        MediaSession mediaSession = b17Var.a;
        b17Var.g = arrayList;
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
                queueItem = k17.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w() {
        ne6 ne6Var = (ne6) this.c;
        ne6Var.getClass();
        ne6Var.a(false);
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.w0(int):void");
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.x0(int):void");
    }

    public final void y0(oe6 oe6Var, le6 le6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        ne6 ne6Var = new ne6(this, myLooper, oe6Var, le6Var, i, SystemClock.elapsedRealtime());
        if (((ne6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        w2f.p(z);
        this.c = ne6Var;
        ne6Var.b();
    }

    @Override
    public final boolean z0() {
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void j(Editable editable) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    public o17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public o17(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public o17(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public o17(CastDevice castDevice, ctf ctfVar) {
        this.a = (byte) 15;
        v2f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = ctfVar;
    }

    public o17(rkc rkcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = rkcVar;
    }

    public o17(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new e23(executorService);
        this.c = new e23(executorService);
        Tasks.forResult(null);
        this.d = new e23(executorService2);
    }

    public o17(lm6 lm6Var) {
        this.a = (byte) 4;
        this.b = lm6Var;
        this.c = w;
        this.d = new int[32];
    }

    public o17() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public o17(gw8 gw8Var) {
        this.a = (byte) 21;
        this.b = gw8Var;
        this.c = new oi2((byte) 0);
        this.d = new ArrayList();
    }

    public o17(zf4 zf4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = zf4Var;
    }

    public o17(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public o17(v17 v17Var) {
        this.a = (byte) 25;
        this.b = new lra(0);
        this.c = new lra(0);
        this.d = new WeakReference(v17Var);
    }

    public o17(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public o17(byte[] bArr, vb6 vb6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = vb6Var;
    }

    public o17(kx6 kx6Var, vb6 vb6Var) {
        this.a = (byte) 12;
        this.b = kx6Var.k;
        this.c = kx6Var.n;
        this.d = vb6Var;
    }

    public o17(m30[] m30VarArr) {
        this.a = (byte) 27;
        ?? bg0Var = new bg0();
        bg0Var.m = 0;
        bg0Var.o = 0;
        bg0Var.p = 0;
        byte[] bArr = hic.b;
        bg0Var.n = bArr;
        bg0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        i30 i30Var = i30.e;
        obj.d = i30Var;
        obj.e = i30Var;
        obj.f = i30Var;
        obj.g = i30Var;
        ByteBuffer byteBuffer = m30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        m30[] m30VarArr2 = new m30[m30VarArr.length + 2];
        this.b = m30VarArr2;
        System.arraycopy(m30VarArr, 0, m30VarArr2, 0, m30VarArr.length);
        this.c = bg0Var;
        this.d = obj;
        m30VarArr2[m30VarArr.length] = bg0Var;
        m30VarArr2[m30VarArr.length + 1] = obj;
    }

    public o17(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o17.<init>(java.lang.String):void");
    }

    public o17(uu2 uu2Var) {
        this.a = (byte) 6;
        this.b = uu2Var;
        this.c = Choreographer.getInstance();
        this.d = new zn(this, (byte) 0);
    }

    public o17(c52 c52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = c52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public o17(byte b) {
        this.a = b;
    }

    public o17(de3 de3Var, ol8 ol8Var) {
        this.a = (byte) 29;
        this.d = de3Var;
        this.b = new HashMap();
        this.c = ol8Var;
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
