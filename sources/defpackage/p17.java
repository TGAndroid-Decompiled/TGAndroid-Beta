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
public class p17 implements se6, r22, gdb, r99, ie8 {
    public static int e;
    public static volatile p17 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final q03 n = new q03((byte) 0);
    public static final ta r = new ta((byte) 29);
    public static final h23 s = new Object();
    public static final byte[] w = new byte[0];
    public static final ne6 x = new ne6(0, -9223372036854775807L);
    public static final ne6 y = new ne6(2, -9223372036854775807L);
    public static final ne6 E = new ne6(3, -9223372036854775807L);

    public p17(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        c17 c17Var;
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
                    c17Var = new c17(context, str);
                    this.b = c17Var;
                } else if (i3 >= 28) {
                    c17Var = new c17(context, str);
                    this.b = c17Var;
                } else {
                    c17Var = new c17(context, str);
                    this.b = c17Var;
                }
                c17 c17Var2 = c17Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                q0(new b17((byte) 1), new Handler(mainLooper));
                c17Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new up4(context, c17Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            pf6.i("tag must not be null or empty");
            throw null;
        }
        pf6.i("context must not be null");
        throw null;
    }

    public static wc3 A(vw6 vw6Var) {
        String uri;
        boolean z;
        boolean z2;
        qk4 qk4Var = new qk4((byte) 5);
        byte[] bArr = null;
        qk4Var.d = null;
        Uri uri2 = vw6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = vw6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        obj.b = qk4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        os5 os5Var = vw6Var.c;
        ws5 ws5Var = os5Var.a;
        if (ws5Var == null) {
            ws5Var = os5Var.c();
            os5Var.a = ws5Var;
        }
        vfc n2 = ws5Var.n();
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
        int i = n61.a;
        qdf qdfVar = new qdf((byte) 17);
        UUID uuid = vw6Var.a;
        uuid.getClass();
        boolean z4 = vw6Var.d;
        boolean z5 = vw6Var.e;
        int[] e2 = twe.e(vw6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            v2f.f(z2);
        }
        wc3 wc3Var = new wc3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, qdfVar);
        byte[] bArr2 = vw6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        v2f.p(wc3Var.x.isEmpty());
        wc3Var.L = bArr;
        return wc3Var;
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
            bundle.setClassLoader(p17.class.getClassLoader());
        }
    }

    public static p17 P(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new p17(context);
                }
            }
        }
        return f;
    }

    public static void g0(ag4 ag4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                ag4Var.b(str, "aqs.".concat(str2)).createNewFile();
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
        if (!((Boolean) new g23(0, s, h23.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void z() {
        if (!((Boolean) new g23(0, s, h23.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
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
            jg.f(file, "Failed to create directory for ");
            return null;
        }
    }

    public final void B(int i) {
        pd9 V;
        int Q = Q(i);
        ((pi2) this.c).A(Q);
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
        ((ee3) this.d).c.E();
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
                        if (nt5.class.isAssignableFrom(cls)) {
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
        if (c8f.b()) {
            try {
                c8f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                nt5 nt5Var = (nt5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = nt5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = nt5Var.b((Context) this.d);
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

    public final void F(qu2 qu2Var) {
        wb6 wb6Var;
        w17 w17Var = (w17) ((WeakReference) this.d).get();
        if (w17Var == null) {
            return;
        }
        F0();
        do {
            pu2 pu2Var = (pu2) qu2Var.c.poll();
            if (pu2Var == null) {
                qu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            N(qu2Var.a);
            atomicReference.set(pu2Var.run());
            wb6Var = (wb6) atomicReference.get();
        } while (wb6Var.isDone());
        wb6Var.b(new ko1(this, w17Var, qu2Var, (byte) 26), oq3.a);
    }

    public final void F0() {
        boolean z;
        w17 w17Var = (w17) ((WeakReference) this.d).get();
        if (w17Var != null) {
            if (Looper.myLooper() == w17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
        }
    }

    public final void G(final u07 u07Var) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(u07Var);
        if (qu2Var != null) {
            final fl8 fl8Var = qu2Var.g;
            qu2Var.g = fl8.b;
            qu2Var.c.add(new pu2(u07Var, fl8Var) {
                public final u07 b;

                @Override
                public final wb6 run() {
                    w17 w17Var = (w17) ((WeakReference) p17.this.d).get();
                    if (w17Var != null) {
                        w17Var.n(this.b);
                    }
                    return yr5.b;
                }
            });
            if (qu2Var.f) {
                return;
            }
            qu2Var.f = true;
            F(qu2Var);
        }
    }

    public final rt3 H(dx6 dx6Var) {
        wc3 wc3Var;
        dx6Var.b.getClass();
        vw6 vw6Var = dx6Var.b.c;
        if (vw6Var == null) {
            return rt3.u;
        }
        synchronized (this.b) {
            if (!vw6Var.equals((vw6) this.c)) {
                this.c = vw6Var;
                this.d = A(vw6Var);
            }
            wc3Var = (wc3) this.d;
            wc3Var.getClass();
        }
        return wc3Var;
    }

    public final java.lang.Object I(android.graphics.Bitmap r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.I(android.graphics.Bitmap):java.lang.Object");
    }

    public qk0 J() {
        int[] iArr;
        mm6 mm6Var = (mm6) this.b;
        int i = mm6Var.a;
        int i2 = mm6Var.b;
        qk0 qk0Var = new qk0(i, i2);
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
            byte[] b = mm6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = mm6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        qk0Var.c(i27, i25);
                    }
                }
            }
            return qk0Var;
        }
        throw or7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((gw8) this.b).b).getChildAt(Q(i));
    }

    public final int L() {
        return ((RecyclerView) ((gw8) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final ks5 M() {
        F0();
        return ks5.q(((ct) this.b).values());
    }

    public final u07 N(Object obj) {
        F0();
        return (u07) ((ct) this.b).get(obj);
    }

    public final long O() {
        cd3 cd3Var = (cd3) this.d;
        if (cd3Var != null) {
            return cd3Var.d;
        }
        return -1L;
    }

    public final int Q(int i) {
        pi2 pi2Var = (pi2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((gw8) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int t = i - (i2 - pi2Var.t(i2));
                if (t == 0) {
                    while (pi2Var.y(i2)) {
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

    public final uz0 S(u07 u07Var) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(u07Var);
        if (qu2Var != null) {
            return qu2Var.b;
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

    public final void X(defpackage.z83 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.m19 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.X(z83, android.net.Uri, java.util.Map, long, long, m19):void");
    }

    public final boolean Y(u07 u07Var) {
        F0();
        if (((ct) this.c).get(u07Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        if (((oe6) this.c) != null) {
            return true;
        }
        return false;
    }

    public final void a(Object obj, u07 u07Var, vea veaVar, fl8 fl8Var) {
        ct ctVar = (ct) this.c;
        F0();
        u07 N = N(obj);
        if (N == null) {
            ((ct) this.b).put(obj, u07Var);
            wxb wxbVar = wxb.a;
            d8c d8cVar = d8c.b;
            w17 w17Var = (w17) ((WeakReference) this.d).get();
            if (w17Var != null) {
                w17Var.t();
                ul8 ul8Var = w17Var.t;
                wxbVar = ul8Var.T0();
                if (ul8Var.m0(30)) {
                    d8cVar = ul8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new lra(0);
            ctVar.put(u07Var, new qu2(obj, obj2, veaVar, fl8Var, wxbVar, d8cVar));
            return;
        }
        qu2 qu2Var = (qu2) ctVar.get(N);
        qu2Var.getClass();
        qu2Var.d = veaVar;
        qu2Var.e = fl8Var;
    }

    public final boolean a0(u07 u07Var, int i) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(u07Var);
        w17 w17Var = (w17) ((WeakReference) this.d).get();
        if (qu2Var != null && qu2Var.e.a(i) && w17Var != null) {
            w17Var.t();
            if (w17Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(ArrayList arrayList) {
        ld1 ld1Var = (ld1) this.c;
        if (ld1Var.getParent() == null) {
            ((gd1) this.d).b.i();
        } else {
            ld1Var.setSegments(arrayList);
        }
    }

    public final boolean c0(u07 u07Var, int i) {
        boolean z;
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(u07Var);
        if (qu2Var != null) {
            vea veaVar = qu2Var.d;
            veaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            v2f.e("Use contains(Command) for custom command", z);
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
        qu2 qu2Var = (qu2) ((ct) this.c).get(u07Var);
        if (qu2Var != null) {
            ws5 ws5Var = qu2Var.d.a;
            ueaVar.getClass();
            if (ws5Var.contains(ueaVar) || so2.i(ueaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e(long j, long j2, boolean z) {
        ((hd1) this.b).h(j, j2, z);
    }

    public final void f(u07 u07Var, int i, pu2 pu2Var) {
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).get(u07Var);
        if (qu2Var != null) {
            fl8 fl8Var = qu2Var.g;
            fl8Var.getClass();
            el8 el8Var = new el8(fl8Var);
            el8Var.a.b(i);
            qu2Var.g = el8Var.b();
            qu2Var.c.add(pu2Var);
        }
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            oe6 oe6Var = (oe6) this.c;
            if (oe6Var != null) {
                int i = oe6Var.a;
                IOException iOException2 = oe6Var.e;
                if (iOException2 != null && oe6Var.f > i) {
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
        gd1 gd1Var = (gd1) this.d;
        fd1 fd1Var = gd1Var.a;
        hd1 hd1Var = gd1Var.c;
        if (hd1Var != null) {
            hd1Var.e();
            gd1Var.c = null;
        }
        ld1 ld1Var = (ld1) this.c;
        if (ld1Var.getParent() != null) {
            fd1Var.N(ld1Var);
        }
        new c41(fd1Var.k(), fd1Var.l()).Q(2131624012, 36, qf6.M0(2131744347, null)).k(true);
    }

    public final void h0(qe6 qe6Var) {
        bf9 bf9Var = (bf9) this.b;
        oe6 oe6Var = (oe6) this.c;
        if (oe6Var != null) {
            oe6Var.a(true);
        }
        if (qe6Var != null) {
            bf9Var.execute(new gw3(qe6Var, (byte) 24));
        }
        w95 w95Var = bf9Var.b;
        bf9Var.a.shutdown();
    }

    public final void i(gj2 gj2Var) {
        if (((dj2) this.b) == null) {
            this.b = new dj2();
        }
        for (int i = 0; i < gj2Var.b.size(); i++) {
            dj2 dj2Var = (dj2) this.b;
            fj2 h2 = gj2Var.h(i);
            dj2Var.h.put(h2.d, h2);
            dj2Var.g();
        }
    }

    public final void i0(vj vjVar) {
        ol8 ol8Var = (ol8) ((HashMap) this.b).remove(vjVar);
        ol8Var.getClass();
        de3 de3Var = (de3) ((ee3) this.d).o.get(ol8Var);
        if (de3Var != null) {
            synchronized (de3Var) {
                de3Var.d--;
            }
        }
    }

    public final void j0() {
        RecyclerView recyclerView;
        int i;
        ((pi2) this.c).C();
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
    public final void k(android.view.View r13, defpackage.ga9 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.k(android.view.View, ga9, boolean, boolean):void");
    }

    public final void k0(u07 u07Var) {
        ArrayList arrayList;
        F0();
        qu2 qu2Var = (qu2) ((ct) this.c).remove(u07Var);
        if (qu2Var != null) {
            ((ct) this.b).remove(qu2Var.a);
            uz0 uz0Var = qu2Var.b;
            synchronized (uz0Var.c) {
                uz0Var.b = true;
                arrayList = new ArrayList(((ct) uz0Var.d).values());
                ((ct) uz0Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wda) obj).o();
            }
            w17 w17Var = (w17) ((WeakReference) this.d).get();
            if (w17Var != null && !w17Var.i()) {
                hic.X(w17Var.l, new nu2(w17Var, u07Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    public final void l0(gj2 gj2Var) {
        if (((dj2) this.b) != null) {
            for (int i = 0; i < gj2Var.b.size(); i++) {
                dj2 dj2Var = (dj2) this.b;
                dj2Var.h.remove(gj2Var.h(i).d);
                dj2Var.g();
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
        ((c17) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw x07.l(it);
    }

    public final void o(int i, View view, boolean z) {
        int Q;
        RecyclerView recyclerView = (RecyclerView) ((gw8) this.b).b;
        if (i < 0) {
            Q = recyclerView.getChildCount();
        } else {
            Q = Q(i);
        }
        ((pi2) this.c).z(Q, z);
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
        ((d52) this.c).f0.z();
    }

    public final void q0(b17 b17Var, Handler handler) {
        c17 c17Var = (c17) this.b;
        if (b17Var == null) {
            c17Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        c17Var.d(b17Var, handler);
    }

    public final void r0(aj2 aj2Var) {
        gj2 gj2Var;
        gj2 gj2Var2 = (gj2) this.c;
        if (gj2Var2 != null && ((aj2) this.d) == null && aj2Var != null) {
            i(gj2Var2);
        }
        if (((aj2) this.d) != null && (gj2Var = (gj2) this.c) != null && aj2Var == null) {
            l0(gj2Var);
        }
        aj2 aj2Var2 = (aj2) this.d;
        if (aj2Var2 != null) {
            ff9 ff9Var = aj2Var2.a;
            u2f.e("Must be called from the main thread.");
            ff9Var.i.remove(aj2Var2);
        }
        if (aj2Var != null) {
            aj2Var.a.p(aj2Var);
            gj2 gj2Var3 = (gj2) this.c;
            if (gj2Var3 != null) {
                aj2Var.d = gj2Var3;
                aj2Var.g = 0;
                aj2Var.h = 0;
                aj2Var.p();
            }
        }
        this.d = aj2Var;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            d52 d52Var = (d52) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            x22 x22Var = d52Var.d;
            if (!hashMap.isEmpty() && d52Var.f0 != null && !d52Var.W) {
                d52Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof ms6) {
                        ms6 ms6Var = (ms6) obj;
                        String str2 = ms6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = ms6Var.I;
                        }
                        obj2.e = ms6Var.c;
                        obj2.f = ms6Var.g;
                        obj2.k = ms6Var.s;
                        obj2.o = ms6Var.b;
                        CharSequence charSequence = ms6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = ms6Var.n;
                        obj2.j = ms6Var.r;
                        obj2.h = ms6Var.x;
                    }
                }
                rj.X(x22Var.N2, x22Var.k0(), arrayList2.size() + x22Var.f0(), new p42(d52Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        c17 c17Var = (c17) this.b;
        c17Var.h = mediaMetadataCompat;
        MediaSession mediaSession = c17Var.a;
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
        ((pi2) this.c).z(Q, z);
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
        is0 is0Var = (is0) this.d;
        long j3 = is0Var.d;
        x22 x22Var = (x22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = x22Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof ms6) {
                    wdb l = wdb.l((ms6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    ohb D = ohb.D(is0Var.a.getParentActivity(), is0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (ah7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (nhbVar = D.n) != null && nhbVar.getParent() == null) {
                                pl.u3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = pl.q;
                            rectF.set(0.0f, pl.M(100.0f), point.x, pl.M(100.0f) + point.y);
                            D.H = pl.M(8.0f);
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
                            pl.g2(D.b);
                            wdb wdbVar = D.L1;
                            if (wdbVar != null) {
                                D.d1.setText(wdbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new xfb(D, (byte) 26));
                            D.b();
                        }
                    }
                    pl.f3(new tr0(x22Var, (byte) 0), 400L);
                }
            }
        }
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((pi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u() {
        return false;
    }

    public final void u0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.u0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final rb0 v() {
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
            return new rb0((String) this.b, (byte[]) this.c, (wr8) this.d);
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
                        Log.e("MediaSessionCompat", x07.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    pf6.i("queue shouldn't have null items");
                    return;
                }
            }
        }
        c17 c17Var = (c17) this.b;
        MediaSession mediaSession = c17Var.a;
        c17Var.g = arrayList;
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
                queueItem = l17.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final void w() {
        oe6 oe6Var = (oe6) this.c;
        oe6Var.getClass();
        oe6Var.a(false);
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.w0(int):void");
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.x0(int):void");
    }

    public final void y0(pe6 pe6Var, me6 me6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        oe6 oe6Var = new oe6(this, myLooper, pe6Var, me6Var, i, SystemClock.elapsedRealtime());
        if (((oe6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        v2f.p(z);
        this.c = oe6Var;
        oe6Var.b();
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

    public p17(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public p17(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public p17(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public p17(CastDevice castDevice, btf btfVar) {
        this.a = (byte) 15;
        u2f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = btfVar;
    }

    public p17(rkc rkcVar) {
        this.a = (byte) 9;
        ?? obj = new Object();
        obj.c = true;
        this.b = obj;
        this.c = rkcVar;
    }

    public p17(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new f23(executorService);
        this.c = new f23(executorService);
        Tasks.forResult(null);
        this.d = new f23(executorService2);
    }

    public p17(mm6 mm6Var) {
        this.a = (byte) 4;
        this.b = mm6Var;
        this.c = w;
        this.d = new int[32];
    }

    public p17() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public p17(gw8 gw8Var) {
        this.a = (byte) 21;
        this.b = gw8Var;
        this.c = new pi2((byte) 0);
        this.d = new ArrayList();
    }

    public p17(ag4 ag4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ag4Var;
    }

    public p17(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public p17(w17 w17Var) {
        this.a = (byte) 25;
        this.b = new lra(0);
        this.c = new lra(0);
        this.d = new WeakReference(w17Var);
    }

    public p17(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public p17(byte[] bArr, wb6 wb6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = wb6Var;
    }

    public p17(lx6 lx6Var, wb6 wb6Var) {
        this.a = (byte) 12;
        this.b = lx6Var.k;
        this.c = lx6Var.n;
        this.d = wb6Var;
    }

    public p17(n30[] n30VarArr) {
        this.a = (byte) 27;
        ?? cg0Var = new cg0();
        cg0Var.m = 0;
        cg0Var.o = 0;
        cg0Var.p = 0;
        byte[] bArr = hic.b;
        cg0Var.n = bArr;
        cg0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        j30 j30Var = j30.e;
        obj.d = j30Var;
        obj.e = j30Var;
        obj.f = j30Var;
        obj.g = j30Var;
        ByteBuffer byteBuffer = n30.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        n30[] n30VarArr2 = new n30[n30VarArr.length + 2];
        this.b = n30VarArr2;
        System.arraycopy(n30VarArr, 0, n30VarArr2, 0, n30VarArr.length);
        this.c = cg0Var;
        this.d = obj;
        n30VarArr2[n30VarArr.length] = cg0Var;
        n30VarArr2[n30VarArr.length + 1] = obj;
    }

    public p17(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p17.<init>(java.lang.String):void");
    }

    public p17(vu2 vu2Var) {
        this.a = (byte) 6;
        this.b = vu2Var;
        this.c = Choreographer.getInstance();
        this.d = new ao(this, (byte) 0);
    }

    public p17(d52 d52Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = d52Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public p17(byte b) {
        this.a = b;
    }

    public p17(ee3 ee3Var, ol8 ol8Var) {
        this.a = (byte) 29;
        this.d = ee3Var;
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
