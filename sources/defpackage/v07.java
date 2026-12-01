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
public class v07 implements xd6, d22, mcb, x89, rd8 {
    public static int e;
    public static volatile v07 f;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public static final Object h = new Object();
    public static final wz2 n = new wz2((byte) 0);
    public static final sa r = new sa((byte) 29);
    public static final n13 s = new Object();
    public static final byte[] w = new byte[0];
    public static final sd6 x = new sd6(0, -9223372036854775807L);
    public static final sd6 y = new sd6(2, -9223372036854775807L);
    public static final sd6 E = new sd6(3, -9223372036854775807L);

    public v07(Context context, String str, ComponentName componentName, PendingIntent pendingIntent) {
        i07 i07Var;
        Looper mainLooper;
        int i;
        this.a = (byte) 0;
        this.d = new ArrayList();
        ComponentName componentName2 = null;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (componentName == null) {
                    int i2 = fmb.b;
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
                    i07Var = new i07(context, str);
                    this.b = i07Var;
                } else if (i3 >= 28) {
                    i07Var = new i07(context, str);
                    this.b = i07Var;
                } else {
                    i07Var = new i07(context, str);
                    this.b = i07Var;
                }
                i07 i07Var2 = i07Var;
                if (Looper.myLooper() != null) {
                    mainLooper = Looper.myLooper();
                } else {
                    mainLooper = Looper.getMainLooper();
                }
                p0(new h07((byte) 1), new Handler(mainLooper));
                i07Var.a.setMediaButtonReceiver(pendingIntent);
                this.c = new ap4(context, i07Var2.c);
                if (e == 0) {
                    e = (int) (TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()) + 0.5f);
                    return;
                }
                return;
            }
            ue6.j("tag must not be null or empty");
            throw null;
        }
        ue6.j("context must not be null");
        throw null;
    }

    public static cc3 A(bw6 bw6Var) {
        String uri;
        boolean z;
        boolean z2;
        wj4 wj4Var = new wj4((byte) 5);
        byte[] bArr = null;
        wj4Var.d = null;
        Uri uri2 = bw6Var.b;
        if (uri2 == null) {
            uri = null;
        } else {
            uri = uri2.toString();
        }
        boolean z3 = bw6Var.f;
        ?? obj = new Object();
        if (z3 && TextUtils.isEmpty(uri)) {
            z = false;
        } else {
            z = true;
        }
        x1f.f(z);
        obj.b = wj4Var;
        obj.c = uri;
        obj.a = z3;
        obj.d = new HashMap();
        tr5 tr5Var = bw6Var.c;
        bs5 bs5Var = tr5Var.a;
        if (bs5Var == null) {
            bs5Var = tr5Var.c();
            tr5Var.a = bs5Var;
        }
        yec n2 = bs5Var.n();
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
        qcf qcfVar = new qcf((byte) 17);
        UUID uuid = bw6Var.a;
        uuid.getClass();
        boolean z4 = bw6Var.d;
        boolean z5 = bw6Var.e;
        int[] e2 = vve.e(bw6Var.g);
        for (int i2 : e2) {
            if (i2 != 2 && i2 != 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            x1f.f(z2);
        }
        cc3 cc3Var = new cc3(uuid, obj, hashMap, z4, (int[]) e2.clone(), z5, qcfVar);
        byte[] bArr2 = bw6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        }
        x1f.p(cc3Var.x.isEmpty());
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
            bundle.setClassLoader(v07.class.getClassLoader());
        }
    }

    public static v07 Q(Context context) {
        if (f == null) {
            synchronized (h) {
                if (f == null) {
                    f = new v07(context);
                }
            }
        }
        return f;
    }

    public static void e0(ef4 ef4Var, String str, String str2) {
        if (str != null && str2 != null) {
            try {
                ef4Var.b(str, "aqs.".concat(str2)).createNewFile();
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
        yc9 V;
        int R = R(i);
        ((bi2) this.c).y(R);
        RecyclerView recyclerView = (RecyclerView) ((ac9) this.b).b;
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
                        if (ss5.class.isAssignableFrom(cls)) {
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
            ac9 ac9Var = (ac9) this.b;
            yc9 V = RecyclerView.V(view);
            if (V != null) {
                RecyclerView recyclerView = (RecyclerView) ac9Var.b;
                int i = V.r;
                if (recyclerView.e0()) {
                    V.s = i;
                    recyclerView.L0.add(V);
                } else {
                    View view2 = V.a;
                    WeakHashMap weakHashMap = lmc.a;
                    view2.setImportantForAccessibility(i);
                }
                V.r = 0;
            }
        }
    }

    public final Object D(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.b;
        if (d7f.b()) {
            try {
                d7f.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (!hashSet.contains(cls)) {
            if (!hashMap.containsKey(cls)) {
                hashSet.add(cls);
                ss5 ss5Var = (ss5) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = ss5Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            D(cls2, hashSet);
                        }
                    }
                }
                obj = ss5Var.b((Context) this.d);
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
        c17 c17Var = (c17) ((WeakReference) this.d).get();
        if (c17Var == null) {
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
        bb6Var.b(new co1(this, c17Var, xt2Var, (byte) 26), tp3.a);
    }

    public final void F0() {
        boolean z;
        c17 c17Var = (c17) ((WeakReference) this.d).get();
        if (c17Var != null) {
            if (Looper.myLooper() == c17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
        }
    }

    public final void G(final b07 b07Var) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(b07Var);
        if (xt2Var != null) {
            final nk8 nk8Var = xt2Var.g;
            xt2Var.g = nk8.b;
            xt2Var.c.add(new wt2(b07Var, nk8Var) {
                public final b07 b;

                @Override
                public final bb6 run() {
                    c17 c17Var = (c17) ((WeakReference) v07.this.d).get();
                    if (c17Var != null) {
                        c17Var.n(this.b);
                    }
                    return dr5.b;
                }
            });
            if (xt2Var.f) {
                return;
            }
            xt2Var.f = true;
            F(xt2Var);
        }
    }

    public final xs3 H(jw6 jw6Var) {
        cc3 cc3Var;
        jw6Var.b.getClass();
        bw6 bw6Var = jw6Var.b.c;
        if (bw6Var == null) {
            return xs3.u;
        }
        synchronized (this.b) {
            if (!bw6Var.equals((bw6) this.c)) {
                this.c = bw6Var;
                this.d = A(bw6Var);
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
        rl6 rl6Var = (rl6) this.b;
        int i = rl6Var.a;
        int i2 = rl6Var.b;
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
            byte[] b = rl6Var.b((i2 * i4) / 5, (byte[]) this.c);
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
            byte[] a = rl6Var.a();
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
        throw xq7.a();
    }

    public final View K(int i) {
        return ((RecyclerView) ((ac9) this.b).b).getChildAt(R(i));
    }

    public final int M() {
        return ((RecyclerView) ((ac9) this.b).b).getChildCount() - ((ArrayList) this.d).size();
    }

    public final pr5 N() {
        F0();
        return pr5.q(((os) this.b).values());
    }

    public final b07 O(Object obj) {
        F0();
        return (b07) ((os) this.b).get(obj);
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
            int childCount = ((RecyclerView) ((ac9) this.b).b).getChildCount();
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

    public final hz0 S(b07 b07Var) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(b07Var);
        if (xt2Var != null) {
            return xt2Var.b;
        }
        return null;
    }

    public final View T(int i) {
        return ((RecyclerView) ((ac9) this.b).b).getChildAt(i);
    }

    public final int U() {
        return ((RecyclerView) ((ac9) this.b).b).getChildCount();
    }

    public final boolean V() {
        if (((IOException) this.d) != null) {
            return true;
        }
        return false;
    }

    public final void W(View view) {
        ((ArrayList) this.d).add(view);
        ac9 ac9Var = (ac9) this.b;
        yc9 V = RecyclerView.V(view);
        if (V != null) {
            View view2 = V.a;
            RecyclerView recyclerView = (RecyclerView) ac9Var.b;
            int i = V.s;
            if (i != -1) {
                V.r = i;
            } else {
                WeakHashMap weakHashMap = lmc.a;
                V.r = view2.getImportantForAccessibility();
            }
            if (recyclerView.e0()) {
                V.s = 4;
                recyclerView.L0.add(V);
                return;
            }
            WeakHashMap weakHashMap2 = lmc.a;
            view2.setImportantForAccessibility(4);
        }
    }

    public final void X(defpackage.f83 r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, defpackage.u09 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.X(f83, android.net.Uri, java.util.Map, long, long, u09):void");
    }

    public final boolean Y(b07 b07Var) {
        F0();
        if (((os) this.c).get(b07Var) != null) {
            return true;
        }
        return false;
    }

    public final boolean Z() {
        if (((td6) this.c) != null) {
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

    public final boolean a0(b07 b07Var, int i) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(b07Var);
        c17 c17Var = (c17) ((WeakReference) this.d).get();
        if (xt2Var != null && xt2Var.e.a(i) && c17Var != null) {
            c17Var.t();
            if (c17Var.t.q().a(i)) {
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

    public final boolean c0(b07 b07Var, int i) {
        boolean z;
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(b07Var);
        if (xt2Var != null) {
            fea feaVar = xt2Var.d;
            feaVar.getClass();
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            x1f.e("Use contains(Command) for custom command", z);
            for (eea eeaVar : feaVar.a) {
                if (eeaVar.a == i) {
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

    public final boolean d0(b07 b07Var, eea eeaVar) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(b07Var);
        if (xt2Var != null) {
            bs5 bs5Var = xt2Var.d.a;
            eeaVar.getClass();
            if (bs5Var.contains(eeaVar) || eo2.i(eeaVar.b)) {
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
        new p31(sc1Var.j(), sc1Var.l()).Q(2131624012, 36, ve6.M0(2131744355, null)).k(true);
    }

    public final void f(Object obj, b07 b07Var, fea feaVar, nk8 nk8Var) {
        os osVar = (os) this.c;
        F0();
        b07 O = O(obj);
        if (O == null) {
            ((os) this.b).put(obj, b07Var);
            cxb cxbVar = cxb.a;
            i7c i7cVar = i7c.b;
            c17 c17Var = (c17) ((WeakReference) this.d).get();
            if (c17Var != null) {
                c17Var.t();
                cl8 cl8Var = c17Var.t;
                cxbVar = cl8Var.T0();
                if (cl8Var.m0(30)) {
                    i7cVar = cl8Var.f0();
                }
            }
            ?? obj2 = new Object();
            obj2.c = new Object();
            obj2.d = new uqa(0);
            osVar.put(b07Var, new xt2(obj, obj2, feaVar, nk8Var, cxbVar, i7cVar));
            return;
        }
        xt2 xt2Var = (xt2) osVar.get(O);
        xt2Var.getClass();
        xt2Var.d = feaVar;
        xt2Var.e = nk8Var;
    }

    @Override
    public final void g() {
        IOException iOException = (IOException) this.d;
        if (iOException == null) {
            td6 td6Var = (td6) this.c;
            if (td6Var != null) {
                int i = td6Var.a;
                IOException iOException2 = td6Var.e;
                if (iOException2 != null && td6Var.f > i) {
                    throw iOException2;
                }
                return;
            }
            return;
        }
        throw iOException;
    }

    public final void g0(vd6 vd6Var) {
        ke9 ke9Var = (ke9) this.b;
        td6 td6Var = (td6) this.c;
        if (td6Var != null) {
            td6Var.a(true);
        }
        if (vd6Var != null) {
            ke9Var.execute(new mv3(vd6Var, (byte) 24));
        }
        b95 b95Var = ke9Var.b;
        ke9Var.a.shutdown();
    }

    public final void h0(mj mjVar) {
        wk8 wk8Var = (wk8) ((HashMap) this.b).remove(mjVar);
        wk8Var.getClass();
        jd3 jd3Var = (jd3) ((kd3) this.d).o.get(wk8Var);
        if (jd3Var != null) {
            synchronized (jd3Var) {
                jd3Var.d--;
            }
        }
    }

    public final void i(b07 b07Var, int i, wt2 wt2Var) {
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).get(b07Var);
        if (xt2Var != null) {
            nk8 nk8Var = xt2Var.g;
            nk8Var.getClass();
            mk8 mk8Var = new mk8(nk8Var);
            mk8Var.a.b(i);
            xt2Var.g = mk8Var.b();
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
            recyclerView = (RecyclerView) ((ac9) this.b).b;
            if (size < 0) {
                break;
            }
            yc9 V = RecyclerView.V((View) arrayList.get(size));
            if (V != null) {
                int i2 = V.r;
                if (recyclerView.e0()) {
                    V.s = i2;
                    recyclerView.L0.add(V);
                } else {
                    View view = V.a;
                    WeakHashMap weakHashMap = lmc.a;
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
    public final void j(android.view.View r13, defpackage.m99 r14, boolean r15, boolean r16) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.j(android.view.View, m99, boolean, boolean):void");
    }

    public final void j0(b07 b07Var) {
        ArrayList arrayList;
        F0();
        xt2 xt2Var = (xt2) ((os) this.c).remove(b07Var);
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
                ((gda) obj).o();
            }
            c17 c17Var = (c17) ((WeakReference) this.d).get();
            if (c17Var != null && !c17Var.i()) {
                jhc.X(c17Var.l, new ut2(c17Var, b07Var, (byte) 0));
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
        ((i07) this.b).a.setActive(z);
        Iterator it = ((ArrayList) this.d).iterator();
        if (!it.hasNext()) {
            return;
        }
        throw sw6.l(it);
    }

    public final void n(int i, View view, boolean z) {
        int R;
        RecyclerView recyclerView = (RecyclerView) ((ac9) this.b).b;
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
        yc9 V = RecyclerView.V(view);
        recyclerView.i0(view);
        bc9 bc9Var = recyclerView.x;
        if (bc9Var != null && V != null) {
            bc9Var.y(V);
        }
        ArrayList arrayList = recyclerView.Q;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((lc9) recyclerView.Q.get(size)).c();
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
            s5d.j("Null backendName");
        }
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    public final void p0(h07 h07Var, Handler handler) {
        i07 i07Var = (i07) this.b;
        if (h07Var == null) {
            i07Var.d(null, null);
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        i07Var.d(h07Var, handler);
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
            oe9 oe9Var = mi2Var2.a;
            w1f.e("Must be called from the main thread.");
            oe9Var.i.remove(mi2Var2);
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
                    if (obj instanceof sr6) {
                        sr6 sr6Var = (sr6) obj;
                        String str2 = sr6Var.h;
                        if (str2 != null) {
                            obj2.c = str2;
                        } else {
                            obj2.c = sr6Var.I;
                        }
                        obj2.e = sr6Var.c;
                        obj2.f = sr6Var.g;
                        obj2.k = sr6Var.s;
                        obj2.o = sr6Var.b;
                        CharSequence charSequence = sr6Var.a;
                        if (charSequence != null) {
                            str = charSequence.toString();
                        } else {
                            str = null;
                        }
                        obj2.d = str;
                        obj2.i = sr6Var.n;
                        obj2.j = sr6Var.r;
                        obj2.h = sr6Var.x;
                    }
                }
                ij.X(j22Var.N2, j22Var.k0(), arrayList2.size() + j22Var.f0(), new b42(p42Var, arrayList2, z2, i, (byte) 0));
            }
        }
    }

    public final void s0(MediaMetadataCompat mediaMetadataCompat) {
        i07 i07Var = (i07) this.b;
        i07Var.h = mediaMetadataCompat;
        MediaSession mediaSession = i07Var.a;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.t0(android.support.v4.media.session.PlaybackStateCompat):void");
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
        RecyclerView recyclerView = (RecyclerView) ((ac9) this.b).b;
        if (i < 0) {
            R = recyclerView.getChildCount();
        } else {
            R = R(i);
        }
        ((bi2) this.c).x(R, z);
        if (z) {
            W(view);
        }
        yc9 V = RecyclerView.V(view);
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
                        Log.e("MediaSessionCompat", sw6.n(j, "Found duplicate queue id: "), new IllegalArgumentException("id of each queue item should be unique"));
                    }
                    hashSet.add(Long.valueOf(j));
                } else {
                    ue6.j("queue shouldn't have null items");
                    return;
                }
            }
        }
        i07 i07Var = (i07) this.b;
        MediaSession mediaSession = i07Var.a;
        i07Var.g = arrayList;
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
                queueItem = r07.a(mediaSessionCompat$QueueItem2.a.b(), mediaSessionCompat$QueueItem2.b);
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
        if (((gr8) this.d) == null) {
            str = str.concat(" priority");
        }
        if (str.isEmpty()) {
            return new db0((String) this.b, (byte[]) this.c, (gr8) this.d);
        }
        qmb.g("Missing required properties:".concat(str));
        return null;
    }

    public final void v0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.v0(int):void");
    }

    public final void w() {
        td6 td6Var = (td6) this.c;
        td6Var.getClass();
        td6Var.a(false);
    }

    public final void w0(int r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.w0(int):void");
    }

    @Override
    public final boolean x() {
        return false;
    }

    public final void x0(ud6 ud6Var, rd6 rd6Var, int i) {
        boolean z;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        this.d = null;
        td6 td6Var = new td6(this, myLooper, ud6Var, rd6Var, i, SystemClock.elapsedRealtime());
        if (((td6) this.c) == null) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        this.c = td6Var;
        td6Var.b();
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
        tgb tgbVar;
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
                if (next instanceof sr6) {
                    cdb l = cdb.l((sr6) next);
                    l.J0 = j3;
                    l.K0 = str;
                    l.z();
                    ugb D = ugb.D(vr0Var.a.getParentActivity(), vr0Var.b);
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
                            if (windowManager != null && (tgbVar = D.n) != null && tgbVar.getParent() == null) {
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
                            hgb hgbVar = D.i0;
                            boolean z5 = D.K;
                            if (!z5 && z5) {
                                i4 = -14737633;
                            } else {
                                i4 = 0;
                            }
                            hgbVar.setBackgroundColor(i4);
                            D.r.setTranslationX(0.0f);
                            D.r.setTranslationY(0.0f);
                            D.r.b(0.0f);
                            D.r.setScaleX(1.0f);
                            D.r.setScaleY(1.0f);
                            D.L = 0.0f;
                            gl.f2(D.b);
                            cdb cdbVar = D.L1;
                            if (cdbVar != null) {
                                D.d1.setText(cdbVar.C0);
                            }
                            D.J(1, false);
                            D.l0(-1, false, false);
                            D.c1.b(false, false);
                            D.c1.b(true, true);
                            D.e(1.0f, true, new dfb(D, (byte) 26));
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

    public v07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public v07(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public v07(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public v07(CastDevice castDevice, bsf bsfVar) {
        this.a = (byte) 15;
        w1f.i(castDevice, "CastDevice parameter cannot be null");
        this.b = castDevice;
        this.c = bsfVar;
    }

    public v07(jk0 jk0Var) {
        this.a = (byte) 9;
        this.b = new ek0();
        this.c = jk0Var;
    }

    public v07(ExecutorService executorService, ExecutorService executorService2) {
        this.a = (byte) 3;
        executorService.getClass();
        executorService2.getClass();
        this.b = new l13(executorService);
        this.c = new l13(executorService);
        Tasks.forResult(null);
        this.d = new l13(executorService2);
    }

    public v07(rl6 rl6Var) {
        this.a = (byte) 4;
        this.b = rl6Var;
        this.c = w;
        this.d = new int[32];
    }

    public v07() {
        this.a = (byte) 28;
        this.b = new Object();
    }

    public v07(ac9 ac9Var) {
        this.a = (byte) 21;
        this.b = ac9Var;
        this.c = new bi2((byte) 0);
        this.d = new ArrayList();
    }

    public v07(ef4 ef4Var) {
        this.a = (byte) 2;
        this.c = null;
        this.d = null;
        this.b = ef4Var;
    }

    public v07(File file) {
        this.a = (byte) 7;
        this.b = file;
        this.c = new File(file.getPath() + ".new");
        this.d = new File(file.getPath() + ".bak");
    }

    public v07(c17 c17Var) {
        this.a = (byte) 25;
        this.b = new uqa(0);
        this.c = new uqa(0);
        this.d = new WeakReference(c17Var);
    }

    public v07(Context context) {
        this.a = (byte) 1;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }

    public v07(byte[] bArr, bb6 bb6Var) {
        this.a = (byte) 12;
        this.b = bArr;
        this.c = null;
        this.d = bb6Var;
    }

    public v07(rw6 rw6Var, bb6 bb6Var) {
        this.a = (byte) 12;
        this.b = rw6Var.k;
        this.c = rw6Var.n;
        this.d = bb6Var;
    }

    public v07(z20[] z20VarArr) {
        this.a = (byte) 27;
        ?? of0Var = new of0();
        of0Var.m = 0;
        of0Var.o = 0;
        of0Var.p = 0;
        byte[] bArr = jhc.b;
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

    public v07(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v07.<init>(java.lang.String):void");
    }

    public v07(m25 m25Var) {
        this.a = (byte) 6;
        this.b = m25Var;
        this.c = Choreographer.getInstance();
        this.d = new mn(this, (byte) 0);
    }

    public v07(p42 p42Var, HashMap hashMap, ArrayList arrayList) {
        this.a = (byte) 19;
        this.c = p42Var;
        this.b = hashMap;
        this.d = arrayList;
    }

    public v07(byte b) {
        this.a = b;
    }

    public v07(kd3 kd3Var, wk8 wk8Var) {
        this.a = (byte) 29;
        this.d = kd3Var;
        this.b = new HashMap();
        this.c = wk8Var;
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
