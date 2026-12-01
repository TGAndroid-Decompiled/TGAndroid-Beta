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
public class u07 implements wd6, d22, jcb, v89, od8 {
    public static int e;
    public static volatile u07 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final wz2 n = new wz2((byte) 0);
    public static final sa r = new sa((byte) 29);
    public static final n13 s = new Object();
    public static final byte[] w = new byte[0];
    public static final rd6 x = new rd6(0, -9223372036854775807L);
    public static final rd6 y = new rd6(2, -9223372036854775807L);
    public static final rd6 E = new rd6(3, -9223372036854775807L);

    public u07(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        h07 h07Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = cmb.b;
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
                    h07Var = new h07(context, str);
                    this.b = h07Var;
                } else if (i3 >= 28) {
                    h07Var = new h07(context, str);
                    this.b = h07Var;
                } else {
                    h07Var = new h07(context, str);
                    this.b = h07Var;
                }
                h07 h07Var2 = h07Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                p0(new g07((byte) 1), new Handler(mainLooper));
                h07Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new zo4(context, h07Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            te6.j("tag must not be null or empty");
            throw null;
        }
        te6.j("context must not be null");
        throw null;
    }

    public static cc3 A(aw6 aw6Var) {
        String uri;
        boolean z;
        boolean z2;
        wj4 wj4Var = new wj4((byte) 5);
        byte[] bArr = null;
        wj4Var.d = null;
        Uri uri2 = aw6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = aw6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        u1f.f(z);
        obj.b = wj4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        sr5 sr5Var = aw6Var.c;
        as5 as5Var = sr5Var.a;
        if (as5Var == null) {
            as5Var = sr5Var.c();
            sr5Var.a = as5Var;
        }
        vec n2 = as5Var.n();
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
        int i = a61.a;
        ncf ncfVar = new ncf((byte) 17);
        UUID uuid = aw6Var.a;
        uuid.getClass();
        boolean z4 = aw6Var.d;
        boolean z5 = aw6Var.e;
        int[] e2 = sve.e(aw6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            u1f.f(z2);
        }
        cc3 cc3Var = new cc3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, ncfVar);
        byte[] bArr2 = aw6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        u1f.p(cc3Var.x.isEmpty());
        cc3Var.L = bArr;
        return cc3Var;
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
            bundle.setClassLoader(u07.class.getClassLoader());
        }
    }

    public static u07 Q(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new u07(context);
                }
            }
        }
        return f;
    }

    public static void e0(df4 df4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                df4Var.b(str, "aqs.".concat(str2)).createNewFile();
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

    public static final void y() {
        if (!((Boolean) new m13(0, s, n13.class, "isBackgroundThread", "isBackgroundThread()Z", 0, (byte) 0).invoke()).booleanValue()) {
            String str = "Must be called on a background thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public static final void z() {
        if (!((Boolean) new m13(0, s, n13.class, "isBlockingThread", "isBlockingThread()Z", 0, (byte) 1).invoke()).booleanValue()) {
            String str = "Must be called on a blocking thread, was called on " + Thread.currentThread().getName() + '.';
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
        }
    }

    public final synchronized void A0() {
        ((kd3) this.d).c.E();
    }

    public final void B(int i) {
        vc9 V;
        int R = R(i);
        ((bi2) this.c).y(R);
        RecyclerView recyclerView = (RecyclerView) ((xb9) this.b).b;
        View childAt = recyclerView.getChildAt(R);
        if (childAt != null && (V = RecyclerView.V(childAt)) != null) {
            if (V.l() && !V.r()) {
                throw new IllegalArgumentException("called detach on an already detached child " + V + recyclerView.D());
            }
            V.a(256);
        }
        RecyclerView.d(recyclerView, R);
    }

    @Override
    public final boolean B0() {
        return true;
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
                        if (rs5.class.isAssignableFrom(cls)) {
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
            xb9 xb9Var = (xb9) this.b;
            vc9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) xb9Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = imc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (a7f.b()) {
            try {
                a7f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                rs5 rs5Var = (rs5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = rs5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = rs5Var.b((Context) this.d);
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

    public final void F(xt2 xt2Var) {
        bb6 bb6Var;
        b17 b17Var = (b17) ((WeakReference) this.d).get();
        if (b17Var == null) {
            return;
        }
        F0();
        do {
            wt2 wt2Var = (wt2) xt2Var.c.poll();
            if (wt2Var == null) {
                xt2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            O(xt2Var.a);
            atomicReference.set(wt2Var.run());
            bb6Var = (bb6) atomicReference.get();
        } while (bb6Var.isDone());
        bb6Var.b(new co1(this, b17Var, xt2Var, (byte) 26), sp3.a);
    }

    public final void F0() {
        boolean z;
        b17 b17Var = (b17) ((WeakReference) this.d).get();
        if (b17Var != null) {
            if (Looper.myLooper() == b17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
        }
    }

    public final void G(final a07 a07Var) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(a07Var);
        if (xt2Var != null) {
            final lk8 lk8Var = xt2Var.g;
            xt2Var.g = lk8.b;
            xt2Var.c.add(new wt2(a07Var, lk8Var) {
                public final a07 b;

                @Override
                public final bb6 run() {
                    b17 b17Var = (b17) ((WeakReference) u07.this.d).get();
                    if (b17Var != null) {
                        b17Var.n(this.b);
                    }
                    return cr5.b;
                }
            });
            if (xt2Var.f) {
                return;
            }
            xt2Var.f = true;
            F(xt2Var);
        }
    }

    public final ws3 H(iw6 iw6Var) {
        cc3 cc3Var;
        iw6Var.b.getClass();
        aw6 aw6Var = iw6Var.b.c;
        if (aw6Var == null) {
            return ws3.u;
        }
        synchronized (this.b) {
            if (!aw6Var.equals((aw6) this.c)) {
                this.c = aw6Var;
                this.d = A(aw6Var);
            }
            cc3Var = (cc3) this.d;
            cc3Var.getClass();
        }
        return cc3Var;
    }

    public final Object I(Bitmap bitmap) {
        ek0 ek0Var = (ek0) this.b;
        if (ek0Var.a(bitmap)) {
            this.d = ((jk0) this.c).a(bitmap);
            ek0Var.b(bitmap);
        }
        return this.d;
    }

    public ck0 J() {
        int[] iArr;
        ql6 ql6Var = (ql6) this.b;
        int i = ql6Var.a;
        int i2 = ql6Var.b;
        ck0 ck0Var = new ck0(i, i2);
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
            byte[] b = ql6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = ql6Var.a();
            for (int i25 = 0; i25 < i2; i25++) {
                int i26 = i25 * i;
                for (int i27 = 0; i27 < i; i27++) {
                    if ((a[i26 + i27] & 255) < i24) {
                        ck0Var.c(i27, i25);
                    }
                }
            }
            return ck0Var;
        }
        throw uq7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((xb9) this.b).b).getChildAt(R(i));
    }

    public final int M() {
        return ((RecyclerView) ((xb9) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final or5 N() {
        F0();
        return or5.q(((os) this.b).values());
    }

    public final a07 O(Object obj) {
        F0();
        return (a07) ((os) this.b).get(obj);
    }

    public final long P() {
        ic3 ic3Var = (ic3) this.d;
        if (ic3Var != null) {
            return ic3Var.d;
        }
        return -1L;
    }

    public final int R(int i) {
        bi2 bi2Var = (bi2) this.c;
        if (i >= 0) {
            int childCount = ((RecyclerView) ((xb9) this.b).b).getChildCount();
            int i2 = i;
            while (i2 < childCount) {
                int s2 = i - (i2 - bi2Var.s(i2));
                if (s2 == 0) {
                    while (bi2Var.w(i2)) {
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

    public final hz0 S(a07 a07Var) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(a07Var);
        if (xt2Var != null) {
            return xt2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((xb9) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((xb9) this.b).b).getChildCount();
    }

    public final boolean V() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        xb9 xb9Var = (xb9) this.b;
        vc9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) xb9Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = imc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = imc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void X(defpackage.f83 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.r09 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.X(f83, android.net.Uri, java.util.Map, long, long, r09):void");
    }

    public final boolean Y(a07 a07Var) {
        F0();
        if (((os) this.c).get(a07Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        if (((sd6) this.c) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void a(ArrayList arrayList) {
        yc1 yc1Var = (yc1) this.c;
        if (yc1Var.getParent() == null) {
            ((tc1) this.d).b.i();
        } else {
            yc1Var.setSegments(arrayList);
        }
    }

    public final boolean a0(a07 a07Var, int i) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(a07Var);
        b17 b17Var = (b17) ((WeakReference) this.d).get();
        if (xt2Var != null && xt2Var.e.a(i) && b17Var != null) {
            b17Var.t();
            if (b17Var.t.q().a(i)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void c(long j, long j2, boolean z) {
        ((uc1) this.b).h(j, j2, z);
    }

    public final boolean c0(a07 a07Var, int i) {
        boolean z;
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(a07Var);
        if (xt2Var != null) {
            cea ceaVar = xt2Var.d;
            ceaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            u1f.e("Use contains(Command) for custom command", z);
            for (bea beaVar : ceaVar.a) {
                if (beaVar.a == i) {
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

    public final boolean d0(a07 a07Var, bea beaVar) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(a07Var);
        if (xt2Var != null) {
            as5 as5Var = xt2Var.d.a;
            beaVar.getClass();
            if (as5Var.contains(beaVar) || eo2.i(beaVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void e() {
        tc1 tc1Var = (tc1) this.d;
        sc1 sc1Var = tc1Var.a;
        uc1 uc1Var = tc1Var.c;
        if (uc1Var != null) {
            uc1Var.e();
            tc1Var.c = null;
        }
        yc1 yc1Var = (yc1) this.c;
        if (yc1Var.getParent() != null) {
            sc1Var.K(yc1Var);
        }
        new p31(sc1Var.j(), sc1Var.l()).Q(2131624012, 36, ue6.M0(2131744355, null)).k(true);
    }

    public final void f(Object obj, a07 a07Var, cea ceaVar, lk8 lk8Var) {
        os osVar = (os) this.c;
        F0();
        a07 O = O(obj);
        if (O == null) {
            ((os) this.b).put(obj, a07Var);
            zwb zwbVar = zwb.a;
            f7c f7cVar = f7c.b;
            b17 b17Var = (b17) ((WeakReference) this.d).get();
            if (b17Var != null) {
                b17Var.t();
                al8 al8Var = b17Var.t;
                zwbVar = al8Var.T0();
                if (al8Var.m0(30)) {
                    f7cVar = al8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new rqa(0);
            osVar.put(a07Var, new xt2(obj, obj2, ceaVar, lk8Var, zwbVar, f7cVar));
            return;
        }
        xt2 xt2Var = (xt2) osVar.get(O);
        xt2Var.getClass();
        xt2Var.d = ceaVar;
        xt2Var.e = lk8Var;
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            sd6 sd6Var = (sd6) this.c;
            if (sd6Var != null) {
                int i = sd6Var.a;
                IOException iOException2 = sd6Var.e;
                if (iOException2 != null && sd6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void g0(ud6 ud6Var) {
        he9 he9Var = (he9) this.b;
        sd6 sd6Var = (sd6) this.c;
        if (sd6Var != null) {
            sd6Var.a(true);
        }
        if (ud6Var != null) {
            he9Var.execute(new lv3(ud6Var, (byte) 24));
        }
        a95 a95Var = he9Var.b;
        he9Var.a.shutdown();
    }

    public final void h0(mj mjVar) {
        uk8 uk8Var = (uk8) ((HashMap) this.b).remove(mjVar);
        uk8Var.getClass();
        jd3 jd3Var = (jd3) ((kd3) this.d).o.get(uk8Var);
        if (jd3Var != null) {
            synchronized (jd3Var) {
                jd3Var.d--;
            }
        }
    }

    public final void i(a07 a07Var, int i, wt2 wt2Var) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(a07Var);
        if (xt2Var != null) {
            lk8 lk8Var = xt2Var.g;
            lk8Var.getClass();
            kk8 kk8Var = new kk8(lk8Var);
            kk8Var.a.b(i);
            xt2Var.g = kk8Var.b();
            xt2Var.c.add(wt2Var);
        }
    }

    public final void i0() {
        RecyclerView recyclerView;
        int i;
        ((bi2) this.c).z();
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        while (true) {
            size--;
            recyclerView = (RecyclerView) ((xb9) this.b).b;
            if (size < 0) {
                break;
            }
            vc9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = imc.a;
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
    public final void j(android.view.View r13, defpackage.k99 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.j(android.view.View, k99, boolean, boolean):void");
    }

    public final void j0(a07 a07Var) {
        ArrayList arrayList;
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).remove(a07Var);
        if (xt2Var != null) {
            ((os) this.b).remove(xt2Var.a);
            hz0 hz0Var = xt2Var.b;
            synchronized (hz0Var.c) {
                hz0Var.b = true;
                arrayList = new ArrayList(((os) hz0Var.d).values());
                ((os) hz0Var.d).clear();
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((dda) obj).o();
            }
            b17 b17Var = (b17) ((WeakReference) this.d).get();
            if (b17Var != null && !b17Var.i()) {
                ghc.X(b17Var.l, new ut2(b17Var, a07Var, (byte) 0));
            }
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    public final void k0(si2 si2Var) {
        if (((pi2) this.b) != null) {
            for (int i = 0; i < si2Var.a.size(); i++) {
                pi2 pi2Var = (pi2) this.b;
                pi2Var.h.remove(si2Var.b(i).d);
                pi2Var.g();
            }
        }
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m(si2 si2Var) {
        if (((pi2) this.b) == null) {
            this.b = new pi2();
        }
        for (int i = 0; i < si2Var.a.size(); i++) {
            pi2 pi2Var = (pi2) this.b;
            ri2 b = si2Var.b(i);
            pi2Var.h.put(b.d, b);
            pi2Var.g();
        }
    }

    public final void m0(boolean z) {
        ((h07) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw rw6.l(it);
    }

    public final void n(int i, View view, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((xb9) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((bi2) this.c).x(R, z);
        if (z) {
            W(view);
        }
        recyclerView.addView(view, R);
        vc9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        yb9 yb9Var = recyclerView.x;
        if (yb9Var != null && V != null) {
            yb9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((ic9) recyclerView.Q.get(size)).c();
            }
        }
    }

    @Override
    public final void o() {
        ((p42) this.c).f0.z();
    }

    public final void o0(String str) {
        if (str != null) {
            this.b = str;
        } else {
            p5d.j("Null backendName");
        }
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    public final void p0(g07 g07Var, Handler handler) {
        h07 h07Var = (h07) this.b;
        if (g07Var == null) {
            h07Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        h07Var.d(g07Var, handler);
    }

    public final void r0(mi2 mi2Var) {
        si2 si2Var;
        si2 si2Var2 = (si2) this.c;
        if (si2Var2 != null && ((mi2) this.d) == null && mi2Var != null) {
            m(si2Var2);
        }
        if (((mi2) this.d) != null && (si2Var = (si2) this.c) != null && mi2Var == null) {
            k0(si2Var);
        }
        mi2 mi2Var2 = (mi2) this.d;
        if (mi2Var2 != null) {
            le9 le9Var = mi2Var2.a;
            t1f.e("Must be called from the main thread.");
            le9Var.i.remove(mi2Var2);
        }
        if (mi2Var != null) {
            mi2Var.a.p(mi2Var);
            si2 si2Var3 = (si2) this.c;
            if (si2Var3 != null) {
                mi2Var.d = si2Var3;
                mi2Var.g = 0;
                mi2Var.h = 0;
                mi2Var.p();
            }
        }
        this.d = mi2Var;
    }

    @Override
    public final void s(int i, boolean z, boolean z2) {
        String str;
        if (!z) {
            p42 p42Var = (p42) this.c;
            HashMap hashMap = (HashMap) this.b;
            ArrayList arrayList = (ArrayList) this.d;
            j22 j22Var = p42Var.d;
            if (!hashMap.isEmpty() && p42Var.f0 != null && !p42Var.W) {
                p42Var.W = true;
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    Object obj = hashMap.get(arrayList.get(i2));
                    ?? obj2 = new Object();
                    arrayList2.add(obj2);
                    if (obj instanceof rr6) {
                        rr6 rr6Var = (rr6) obj;
                        String str2 = rr6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = rr6Var.I;
                        }
                        obj2.e = rr6Var.c;
                        obj2.f = rr6Var.g;
                        obj2.k = rr6Var.s;
                        obj2.o = rr6Var.b;
                        CharSequence charSequence = rr6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = rr6Var.n;
                        obj2.j = rr6Var.r;
                        obj2.h = rr6Var.x;
                    }
                }
                ij.X(j22Var.N2, j22Var.k0(), arrayList2.size() + j22Var.f0(), new b42(p42Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        h07 h07Var = (h07) this.b;
        h07Var.h = mediaMetadataCompat;
        MediaSession mediaSession = h07Var.a;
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
    public final boolean t() {
        return false;
    }

    public final void t0(android.support.v4.media.session.PlaybackStateCompat r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.t0(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public final String toString() {
        switch (this.a) {
            case 21:
                return ((bi2) this.c).toString() + ", hidden list:" + ((ArrayList) this.d).size();
            default:
                return super.toString();
        }
    }

    public final void u(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((xb9) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((bi2) this.c).x(R, z);
        if (z) {
            W(view);
        }
        vc9 V = RecyclerView.V(view);
        if (V != null) {
            if (!V.l() && !V.r()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + V + recyclerView.D());
            }
            V.l &= -257;
        }
        RecyclerView.c(recyclerView, view, R, layoutParams);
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
                        Log.e("MediaSessionCompat", rw6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    te6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        h07 h07Var = (h07) this.b;
        MediaSession mediaSession = h07Var.a;
        h07Var.g = arrayList;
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
                queueItem = q07.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
                mediaSessionCompat$QueueItem2.c = queueItem;
            }
            arrayList2.add(queueItem);
        }
        mediaSession.setQueue(arrayList2);
    }

    public final db0 v() {
        String str;
        if (((String) this.b) == null) {
            str = " backendName";
        } else {
            str = "";
        }
        if (((dr8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new db0((String) this.b, (byte[]) this.c, (dr8) this.d);
        }
        nmb.g("Missing required properties:".concat(str));
        return null;
    }

    public final void v0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.v0(int):void");
    }

    public final void w() {
        sd6 sd6Var = (sd6) this.c;
        sd6Var.getClass();
        sd6Var.a(false);
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.w0(int):void");
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(td6 td6Var, qd6 qd6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        sd6 sd6Var = new sd6(this, myLooper, td6Var, qd6Var, i, SystemClock.elapsedRealtime());
        if (((sd6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        u1f.p(z);
        this.c = sd6Var;
        sd6Var.b();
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
            ag.g(file, "Failed to create directory for ");
            return null;
        }
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        int i4;
        qgb qgbVar;
        String str = (String) this.c;
        vr0 vr0Var = (vr0) this.d;
        long j3 = vr0Var.d;
        j22 j22Var = (j22) this.b;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
        if (!chatAttachAlertPhotoLayout.getSelectedPhotos().isEmpty()) {
            HashMap<Object, Object> selectedPhotos = chatAttachAlertPhotoLayout.getSelectedPhotos();
            chatAttachAlertPhotoLayout.getSelectedPhotosOrder();
            if (selectedPhotos.size() == 1) {
                Object next = selectedPhotos.values().iterator().next();
                if (next instanceof rr6) {
                    zcb l = zcb.l((rr6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    rgb D = rgb.D(vr0Var.a.getParentActivity(), vr0Var.b);
                    RectF rectF = D.I;
                    WindowManager.LayoutParams layoutParams = D.h;
                    int i5 = D.c;
                    WindowManager windowManager = D.f;
                    if (!D.d) {
                        if (fg7.s1(i5).x2()) {
                            i5.b(i5);
                        } else {
                            D.w0 = j3;
                            D.x0 = str;
                            D.v0 = false;
                            D.e = false;
                            D.D2 = false;
                            if (windowManager != null && (qgbVar = D.n) != null && qgbVar.getParent() == null) {
                                gl.t3(windowManager, D.n, layoutParams);
                                windowManager.addView(D.n, layoutParams);
                                D.g0();
                            }
                            D.L1 = l;
                            l.J0 = j3;
                            l.K0 = str;
                            D.P1 = l.K ? 1 : 0;
                            D.t0.g = false;
                            D.K = false;
                            Point point = gl.q;
                            rectF.set(0.0f, gl.M(100.0f), point.x, gl.M(100.0f) + point.y);
                            D.H = gl.M(8.0f);
                            D.r.c();
                            egb egbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            egbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            gl.f2(D.b);
                            zcb zcbVar = D.L1;
                            if (zcbVar != null) {
                                D.d1.setText(zcbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new afb(D, (byte) 27));
                            D.b();
                        }
                    }
                    gl.e3(new gr0(j22Var, (byte) 0), 400L);
                }
            }
        }
    }

    @Override
    public final void L() {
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
    public final void f0(Object obj) {
    }

    @Override
    public final void h(Editable editable) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    public u07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public u07(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public u07(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public u07(CastDevice castDevice, yrf yrfVar) {
        this.a = (byte) 15;
        t1f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = yrfVar;
    }

    public u07(jk0 jk0Var) {
        this.a = (byte) 9;
        this.b = new ek0();
        this.c = jk0Var;
    }

    public u07(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new l13(executorService);
        this.c = new l13(executorService);
        Tasks.forResult(null);
        this.d = new l13(executorService2);
    }

    public u07(ql6 ql6Var) {
        this.a = (byte) 4;
        this.b = ql6Var;
        this.c = w;
        this.d = new int[32];
    }

    public u07() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public u07(xb9 xb9Var) {
        this.a = (byte) 21;
        this.b = xb9Var;
        this.c = new bi2((byte) 0);
        this.d = new ArrayList();
    }

    public u07(df4 df4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = df4Var;
    }

    public u07(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public u07(b17 b17Var) {
        this.a = (byte) 25;
        this.b = new rqa(0);
        this.c = new rqa(0);
        this.d = new WeakReference(b17Var);
    }

    public u07(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public u07(byte[] bArr, bb6 bb6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = bb6Var;
    }

    public u07(qw6 qw6Var, bb6 bb6Var) {
        this.a = (byte) 12;
        this.b = qw6Var.k;
        this.c = qw6Var.n;
        this.d = bb6Var;
    }

    public u07(z20[] z20VarArr) {
        this.a = (byte) 27;
        ?? of0Var = new of0();
        of0Var.m = 0;
        of0Var.o = 0;
        of0Var.p = 0;
        byte[] bArr = ghc.b;
        of0Var.n = bArr;
        of0Var.q = bArr;
        ?? obj = new Object();
        obj.b = 1.0f;
        obj.c = 1.0f;
        v20 v20Var = v20.e;
        obj.d = v20Var;
        obj.e = v20Var;
        obj.f = v20Var;
        obj.g = v20Var;
        ByteBuffer byteBuffer = z20.a;
        obj.j = byteBuffer;
        obj.k = byteBuffer;
        z20[] z20VarArr2 = new z20[z20VarArr.length + 2];
        this.b = z20VarArr2;
        System.arraycopy(z20VarArr, 0, z20VarArr2, 0, z20VarArr.length);
        this.c = of0Var;
        this.d = obj;
        z20VarArr2[z20VarArr.length] = of0Var;
        z20VarArr2[z20VarArr.length + 1] = obj;
    }

    public u07(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u07.<init>(java.lang.String):void");
    }

    public u07(l25 l25Var) {
        this.a = (byte) 6;
        this.b = l25Var;
        this.c = Choreographer.getInstance();
        this.d = new mn(this, (byte) 0);
    }

    public u07(p42 p42Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = p42Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public u07(byte b) {
        this.a = b;
    }

    public u07(kd3 kd3Var, uk8 uk8Var) {
        this.a = (byte) 29;
        this.d = kd3Var;
        this.b = new HashMap();
        this.c = uk8Var;
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
