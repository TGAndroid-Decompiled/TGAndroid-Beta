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
public class j37 implements mg6, z22, zfb, mc9, ch8 {
    public static int e;
    public static volatile j37 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final z03 n = new z03((byte) 0);
    public static final wa r = new wa((byte) 29);
    public static final q23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final hg6 x = new hg6(0, -9223372036854775807L);
    public static final hg6 y = new hg6(2, -9223372036854775807L);
    public static final hg6 E = new hg6(3, -9223372036854775807L);

    public j37(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        w27 w27Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = qpb.b;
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
                    w27Var = new w27(context, str);
                    this.b = w27Var;
                } else if (i3 >= 28) {
                    w27Var = new w27(context, str);
                    this.b = w27Var;
                } else {
                    w27Var = new w27(context, str);
                    this.b = w27Var;
                }
                w27 w27Var2 = w27Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                q0(new v27((byte) 1), new Handler(mainLooper));
                w27Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new kt4(context, w27Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            jh6.j("tag must not be null or empty");
            throw null;
        }
        jh6.j("context must not be null");
        throw null;
    }

    public static gd3 A(qy6 qy6Var) {
        String uri;
        boolean z;
        boolean z2;
        hl4 hl4Var = new hl4((byte) 5);
        byte[] bArr = null;
        hl4Var.d = null;
        Uri uri2 = qy6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = qy6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        p5f.f(z);
        obj.b = hl4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        gu5 gu5Var = qy6Var.c;
        ou5 ou5Var = gu5Var.a;
        if (ou5Var == null) {
            ou5Var = gu5Var.c();
            gu5Var.a = ou5Var;
        }
        lic n2 = ou5Var.n();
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
        egf egfVar = new egf((byte) 17);
        UUID uuid = qy6Var.a;
        uuid.getClass();
        boolean z4 = qy6Var.d;
        boolean z5 = qy6Var.e;
        int[] e2 = jze.e(qy6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            p5f.f(z2);
        }
        gd3 gd3Var = new gd3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, egfVar);
        byte[] bArr2 = qy6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        p5f.p(gd3Var.x.isEmpty());
        gd3Var.L = bArr;
        return gd3Var;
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
            bundle.setClassLoader(j37.class.getClassLoader());
        }
    }

    public static j37 S(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new j37(context);
                }
            }
        }
        return f;
    }

    public static void g0(rg4 rg4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                rg4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void x() {
        if (!((Boolean) new p23(0, s, q23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void y() {
        if (!((Boolean) new p23(0, s, q23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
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
            vg.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void B(int i) {
        ig9 V;
        int T = T(i);
        ((xi2) this.c).z(T);
        RecyclerView recyclerView = (RecyclerView) ((wl8) this.b).b;
        View childAt = recyclerView.getChildAt(T);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, T);
    }

    public final synchronized void B0() {
        ((oe3) this.d).c.E();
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
                        if (fv5.class.isAssignableFrom(cls)) {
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
            wl8 wl8Var = (wl8) this.b;
            ig9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) wl8Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = aqc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (zaf.b()) {
            try {
                zaf.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                fv5 fv5Var = (fv5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = fv5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = fv5Var.b((Context) this.d);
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

    public final void F(zu2 zu2Var) {
        qd6 qd6Var;
        q37 q37Var = (q37) ((WeakReference) this.d).get();
        if (q37Var == null) {
            return;
        }
        F0();
        do {
            yu2 yu2Var = (yu2) zu2Var.c.poll();
            if (yu2Var == null) {
                zu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            Q(zu2Var.a);
            atomicReference.set(yu2Var.run());
            qd6Var = (qd6) atomicReference.get();
        } while (qd6Var.isDone());
        qd6Var.b(new yo1(this, q37Var, zu2Var, (byte) 26), wq3.a);
    }

    public final void F0() {
        boolean z;
        q37 q37Var = (q37) ((WeakReference) this.d).get();
        if (q37Var != null) {
            if (Looper.myLooper() == q37Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
        }
    }

    public final void G(final p27 p27Var) {
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).get(p27Var);
        if (zu2Var != null) {
            final ao8 ao8Var = zu2Var.g;
            zu2Var.g = ao8.b;
            zu2Var.c.add(new yu2(p27Var, ao8Var) {
                public final p27 b;

                @Override
                public final qd6 run() {
                    q37 q37Var = (q37) ((WeakReference) j37.this.d).get();
                    if (q37Var != null) {
                        q37Var.n(this.b);
                    }
                    return qt5.b;
                }
            });
            if (zu2Var.f) {
                return;
            }
            zu2Var.f = true;
            F(zu2Var);
        }
    }

    public final au3 J(yy6 yy6Var) {
        gd3 gd3Var;
        yy6Var.b.getClass();
        qy6 qy6Var = yy6Var.b.c;
        if (qy6Var == null) {
            return au3.u;
        }
        synchronized (this.b) {
            if (!qy6Var.equals((qy6) this.c)) {
                this.c = qy6Var;
                this.d = A(qy6Var);
            }
            gd3Var = (gd3) this.d;
            gd3Var.getClass();
        }
        return gd3Var;
    }

    public final java.lang.Object L(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.L(android.graphics.Bitmap):java.lang.Object");
    }

    public al0 M() {
        int[] iArr;
        ho6 ho6Var = (ho6) this.b;
        int i = ho6Var.a;
        int i2 = ho6Var.b;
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
            byte[] b = ho6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = ho6Var.a();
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
        throw nu7.a();
    }

    public final View N(int i) {
        return ((RecyclerView) ((wl8) this.b).b).getChildAt(T(i));
    }

    public final int O() {
        return ((RecyclerView) ((wl8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final cu5 P() {
        F0();
        return cu5.q(((ot) this.b).values());
    }

    public final p27 Q(Object obj) {
        F0();
        return (p27) ((ot) this.b).get(obj);
    }

    public final long R() {
        md3 md3Var = (md3) this.d;
        if (md3Var != null) {
            return md3Var.d;
        }
        return -1L;
    }

    public final int T(int i) {
        xi2 xi2Var = (xi2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((wl8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int q = i - (i2 - xi2Var.q(i2));
                if (q == 0) {
                    while (xi2Var.x(i2)) {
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

    public final e01 U(p27 p27Var) {
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).get(p27Var);
        if (zu2Var != null) {
            return zu2Var.b;
        }
        return null;
    }

    public final View V(int i) {
        return ((RecyclerView) ((wl8) this.b).b).getChildAt(i);
    }

    public final int W() {
        return ((RecyclerView) ((wl8) this.b).b).getChildCount();
    }

    public final boolean X() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void Y(View view) {
        ((ArrayList) this.d).add(view);
        wl8 wl8Var = (wl8) this.b;
        ig9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) wl8Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = aqc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = aqc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void Z(defpackage.i93 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.n49 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.Z(i93, android.net.Uri, java.util.Map, long, long, n49):void");
    }

    @Override
    public final void a(ArrayList arrayList) {
        vd1 vd1Var = (vd1) this.c;
        if (vd1Var.getParent() == null) {
            ((qd1) this.d).b.i();
        } else {
            vd1Var.setSegments(arrayList);
        }
    }

    @Override
    public final void b(long j, long j2, boolean z) {
        ((rd1) this.b).h(j, j2, z);
    }

    public final boolean b0(p27 p27Var) {
        F0();
        if (((ot) this.c).get(p27Var) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void c() {
        qd1 qd1Var = (qd1) this.d;
        pd1 pd1Var = qd1Var.a;
        rd1 rd1Var = qd1Var.c;
        if (rd1Var != null) {
            rd1Var.e();
            qd1Var.c = null;
        }
        vd1 vd1Var = (vd1) this.c;
        if (vd1Var.getParent() != null) {
            pd1Var.V(vd1Var);
        }
        new m41(pd1Var.k(), pd1Var.o()).Q(2131624012, 36, kh6.M0(2131744296, null)).k(true);
    }

    public final boolean c0() {
        if (((ig6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void d(Object obj, p27 p27Var, iha ihaVar, ao8 ao8Var) {
        ot otVar = (ot) this.c;
        F0();
        p27 Q = Q(obj);
        if (Q == null) {
            ((ot) this.b).put(obj, p27Var);
            o0c o0cVar = o0c.a;
            rac racVar = rac.b;
            q37 q37Var = (q37) ((WeakReference) this.d).get();
            if (q37Var != null) {
                q37Var.t();
                po8 po8Var = q37Var.t;
                o0cVar = po8Var.T0();
                if (po8Var.m0(30)) {
                    racVar = po8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new hua(0);
            otVar.put(p27Var, new zu2(obj, obj2, ihaVar, ao8Var, o0cVar, racVar));
            return;
        }
        zu2 zu2Var = (zu2) otVar.get(Q);
        zu2Var.getClass();
        zu2Var.d = ihaVar;
        zu2Var.e = ao8Var;
    }

    public final boolean d0(p27 p27Var, int i) {
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).get(p27Var);
        q37 q37Var = (q37) ((WeakReference) this.d).get();
        if (zu2Var != null && zu2Var.e.a(i) && q37Var != null) {
            q37Var.t();
            if (q37Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final boolean e0(p27 p27Var, int i) {
        boolean z;
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).get(p27Var);
        if (zu2Var != null) {
            iha ihaVar = zu2Var.d;
            ihaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            p5f.e("Use contains(Command) for custom command", z);
            for (hha hhaVar : ihaVar.a) {
                if (hhaVar.a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void f() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            ig6 ig6Var = (ig6) this.c;
            if (ig6Var != null) {
                int i = ig6Var.a;
                IOException iOException2 = ig6Var.e;
                if (iOException2 != null && ig6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final boolean f0(p27 p27Var, hha hhaVar) {
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).get(p27Var);
        if (zu2Var != null) {
            ou5 ou5Var = zu2Var.d.a;
            hhaVar.getClass();
            if (ou5Var.contains(hhaVar) || bp2.i(hhaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h(p27 p27Var, int i, yu2 yu2Var) {
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).get(p27Var);
        if (zu2Var != null) {
            ao8 ao8Var = zu2Var.g;
            ao8Var.getClass();
            zn8 zn8Var = new zn8(ao8Var);
            zn8Var.a.b(i);
            zu2Var.g = zn8Var.b();
            zu2Var.c.add(yu2Var);
        }
    }

    public final void h0(kg6 kg6Var) {
        uh9 uh9Var = (uh9) this.b;
        ig6 ig6Var = (ig6) this.c;
        if (ig6Var != null) {
            ig6Var.a(true);
        }
        if (kg6Var != null) {
            uh9Var.execute(new qw3(kg6Var, (byte) 24));
        }
        pb5 pb5Var = uh9Var.b;
        uh9Var.a.shutdown();
    }

    public final void i(oj2 oj2Var) {
        if (((lj2) this.b) == null) {
            this.b = new lj2();
        }
        for (int i = 0; i < oj2Var.a.size(); i++) {
            lj2 lj2Var = (lj2) this.b;
            nj2 e2 = oj2Var.e(i);
            lj2Var.h.put(e2.d, e2);
            lj2Var.g();
        }
    }

    public final void j(int i, View view, boolean z) {
        int T;
        RecyclerView recyclerView = (RecyclerView) ((wl8) this.b).b;
        if (i < 0) {
            T = recyclerView.getChildCount();
        } else {
            T = T(i);
        }
        ((xi2) this.c).y(T, z);
        if (z) {
            Y(view);
        }
        recyclerView.addView(view, T);
        ig9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        mf9 mf9Var = recyclerView.x;
        if (mf9Var != null && V != null) {
            mf9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((vf9) recyclerView.Q.get(size)).c();
            }
        }
    }

    public final void j0(hk hkVar) {
        jo8 jo8Var = (jo8) ((HashMap) this.b).remove(hkVar);
        jo8Var.getClass();
        ne3 ne3Var = (ne3) ((oe3) this.d).o.get(jo8Var);
        if (ne3Var != null) {
            synchronized (ne3Var) {
                ne3Var.d--;
            }
        }
    }

    public final void k0() {
        RecyclerView recyclerView;
        int i;
        ((xi2) this.c).B();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((wl8) this.b).b;
            if (size < 0) {
                break;
            }
            ig9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = aqc.a;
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
    public final void l(p1 p1Var) {
        p1Var.run();
    }

    public final void l0(p27 p27Var) {
        ArrayList arrayList;
        F0();
        zu2 zu2Var = (zu2) ((ot) this.c).remove(p27Var);
        if (zu2Var != null) {
            ((ot) this.b).remove(zu2Var.a);
            e01 e01Var = zu2Var.b;
            synchronized (e01Var.c) {
                e01Var.b = true;
                arrayList = new ArrayList(((ot) e01Var.d).values());
                ((ot) e01Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((jga) obj).o();
            }
            q37 q37Var = (q37) ((WeakReference) this.d).get();
            if (q37Var != null && !q37Var.i()) {
                wkc.X(q37Var.l, new wu2(q37Var, p27Var, (byte) 0));
            }
        }
    }

    @Override
    public final void m(android.view.View r13, defpackage.bd9 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.m(android.view.View, bd9, boolean, boolean):void");
    }

    public final void m0(oj2 oj2Var) {
        if (((lj2) this.b) != null) {
            for (int i = 0; i < oj2Var.a.size(); i++) {
                lj2 lj2Var = (lj2) this.b;
                lj2Var.h.remove(oj2Var.e(i).d);
                lj2Var.g();
            }
        }
    }

    @Override
    public final boolean n() {
        return true;
    }

    @Override
    public final boolean o() {
        return false;
    }

    public final void o0(boolean z) {
        ((w27) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw j07.l(it);
    }

    public final void p(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int T;
        RecyclerView recyclerView = (RecyclerView) ((wl8) this.b).b;
        if (i < 0) {
            T = recyclerView.getChildCount();
        } else {
            T = T(i);
        }
        ((xi2) this.c).y(T, z);
        if (z) {
            Y(view);
        }
        ig9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, T, layoutParams);
    }

    public final void p0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            c9d.i("Null backendName");
        }
    }

    public final bc0 q() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((su8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new bc0((String) this.b, (byte[]) this.c, (su8) this.d);
        }
        bqb.d("Missing required properties:".concat(str));
        return null;
    }

    public final void q0(v27 v27Var, Handler handler) {
        w27 w27Var = (w27) this.b;
        if (v27Var == null) {
            w27Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        w27Var.d(v27Var, handler);
    }

    public final void r0(ij2 ij2Var) {
        oj2 oj2Var;
        oj2 oj2Var2 = (oj2) this.c;
        if (oj2Var2 != null && ((ij2) this.d) == null && ij2Var != null) {
            i(oj2Var2);
        }
        if (((ij2) this.d) != null && (oj2Var = (oj2) this.c) != null && ij2Var == null) {
            m0(oj2Var);
        }
        ij2 ij2Var2 = (ij2) this.d;
        if (ij2Var2 != null) {
            yh9 yh9Var = ij2Var2.a;
            o5f.e("Must be called from the main thread.");
            yh9Var.i.remove(ij2Var2);
        }
        if (ij2Var != null) {
            ij2Var.a.p(ij2Var);
            oj2 oj2Var3 = (oj2) this.c;
            if (oj2Var3 != null) {
                ij2Var.d = oj2Var3;
                ij2Var.g = 0;
                ij2Var.h = 0;
                ij2Var.p();
            }
        }
        this.d = ij2Var;
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        MediaMetadata mediaMetadata;
        w27 w27Var = (w27) this.b;
        w27Var.h = mediaMetadataCompat;
        MediaSession mediaSession = w27Var.a;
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
    public final boolean t() {
        return false;
    }

    public final void t0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.t0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((xi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void u() {
        ig6 ig6Var = (ig6) this.c;
        ig6Var.getClass();
        ig6Var.a(false);
    }

    public final void u0(ArrayList arrayList) {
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
                        Log.e("MediaSessionCompat", j07.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    jh6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        w27 w27Var = (w27) this.b;
        MediaSession mediaSession = w27Var.a;
        w27Var.g = arrayList;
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
                queueItem = f37.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    @Override
    public final void v() {
        ((l52) this.c).f0.A();
    }

    public final void v0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.v0(int):void");
    }

    @Override
    public final boolean w() {
        return false;
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.w0(int):void");
    }

    @Override
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        fkb fkbVar;
        String str = (String) this.c;
        ss0 ss0Var = (ss0) this.d;
        long j3 = ss0Var.d;
        f32 f32Var = (f32) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof hu6) {
                    pgb l = pgb.l((hu6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    gkb D = gkb.D(ss0Var.a.getParentActivity(), ss0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (xi7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (fkbVar = D.n) != null && fkbVar.getParent() == null) {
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
                            tjb tjbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            tjbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            bm.h2(D.b);
                            pgb pgbVar = D.L1;
                            if (pgbVar != null) {
                                D.d1.setText(pgbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new pib(D, (byte) 27));
                            D.b();
                        }
                    }
                    bm.g3(new ds0(f32Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final void y0(jg6 jg6Var, gg6 gg6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        ig6 ig6Var = new ig6(this, myLooper, jg6Var, gg6Var, i, SystemClock.elapsedRealtime());
        if (((ig6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        this.c = ig6Var;
        ig6Var.b();
    }

    @Override
    public final void z(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            l52 l52Var = (l52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            f32 f32Var = l52Var.d;
            if (!hashMap.isEmpty() && l52Var.f0 != null && !l52Var.W) {
                l52Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof hu6) {
                        hu6 hu6Var = (hu6) obj;
                        String str2 = hu6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = hu6Var.I;
                        }
                        obj2.e = hu6Var.c;
                        obj2.f = hu6Var.g;
                        obj2.k = hu6Var.s;
                        obj2.o = hu6Var.b;
                        CharSequence charSequence = hu6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = hu6Var.n;
                        obj2.j = hu6Var.r;
                        obj2.h = hu6Var.x;
                    }
                }
                dk.X(f32Var.N2, f32Var.k0(), arrayList2.size() + f32Var.f0(), new x42(l52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    @Override
    public final boolean z0() {
        return true;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void I() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void K(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void k(Editable editable) {
    }

    public j37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public j37(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public j37(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public j37(CastDevice castDevice, qvf qvfVar) {
        this.a = (byte) 15;
        o5f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = qvfVar;
    }

    public j37(ffc ffcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = ffcVar;
    }

    public j37(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new o23(executorService);
        this.c = new o23(executorService);
        Tasks.forResult(null);
        this.d = new o23(executorService2);
    }

    public j37(ho6 ho6Var) {
        this.a = (byte) 4;
        this.b = ho6Var;
        this.c = w;
        this.d = new int[32];
    }

    public j37() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public j37(wl8 wl8Var) {
        this.a = (byte) 21;
        this.b = wl8Var;
        this.c = new xi2((byte) 0);
        this.d = new ArrayList();
    }

    public j37(rg4 rg4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = rg4Var;
    }

    public j37(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public j37(q37 q37Var) {
        this.a = (byte) 25;
        this.b = new hua(0);
        this.c = new hua(0);
        this.d = new WeakReference(q37Var);
    }

    public j37(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public j37(byte[] bArr, qd6 qd6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = qd6Var;
    }

    public j37(gz6 gz6Var, qd6 qd6Var) {
        this.a = (byte) 12;
        this.b = gz6Var.k;
        this.c = gz6Var.n;
        this.d = qd6Var;
    }

    public j37(x30[] x30VarArr) {
        this.a = (byte) 27;
        ?? mg0Var = new mg0();
        mg0Var.m = 0;
        mg0Var.o = 0;
        mg0Var.p = 0;
        byte[] bArr = wkc.b;
        mg0Var.n = bArr;
        mg0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        t30 t30Var = t30.e;
        obj.d = t30Var;
        obj.e = t30Var;
        obj.f = t30Var;
        obj.g = t30Var;
        ByteBuffer byteBuffer = x30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        x30[] x30VarArr2 = new x30[x30VarArr.length + 2];
        this.b = x30VarArr2;
        System.arraycopy(x30VarArr, 0, x30VarArr2, 0, x30VarArr.length);
        this.c = mg0Var;
        this.d = obj;
        x30VarArr2[x30VarArr.length] = mg0Var;
        x30VarArr2[x30VarArr.length + 1] = obj;
    }

    public j37(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j37.<init>(java.lang.String):void");
    }

    public j37(a55 a55Var) {
        this.a = (byte) 6;
        this.b = a55Var;
        this.c = Choreographer.getInstance();
        this.d = new no(this, (byte) 0);
    }

    public j37(l52 l52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = l52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public j37(byte b) {
        this.a = b;
    }

    public j37(oe3 oe3Var, jo8 jo8Var) {
        this.a = (byte) 29;
        this.d = oe3Var;
        this.b = new HashMap();
        this.c = jo8Var;
    }

    @Override
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
