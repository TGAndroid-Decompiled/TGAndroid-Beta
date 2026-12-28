package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class i75 implements h87, c97, gx0, z6a, ok, pz7, p22, mkb, zd1, ile, d87, mj5, tl4, SuccessContinuation, er4 {
    public static volatile i75 c;
    public static volatile i75 e;
    public final byte a;
    public Object b;
    public static final Object d = new Object();
    public static final q5g f = new q5g((byte) 3);

    public i75(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ConcurrentHashMap();
                return;
            case 2:
                kch kchVar = kch.c;
                vrf vrfVar = new vrf(new nah[]{dm5.f, f}, (byte) 11);
                Charset charset = l5h.a;
                this.b = vrfVar;
                return;
            case 10:
                this.b = new CopyOnWriteArrayList();
                return;
            case 13:
                this.b = new LongSparseArray();
                return;
            case 24:
                this.b = new LinkedHashMap();
                return;
            case 27:
                return;
            default:
                this.b = new HashSet();
                return;
        }
    }

    public static i75 A() {
        if (e == null) {
            synchronized (d) {
                if (e == null) {
                    e = new i75((byte) 1);
                }
            }
        }
        i75 i75Var = e;
        dvh.h(i75Var);
        return i75Var;
    }

    @Override
    public final boolean A0(j87 j87Var) {
        Window.Callback callback;
        nq nqVar = (nq) this.b;
        if (j87Var == j87Var.k() && nqVar.S && (callback = nqVar.f.getCallback()) != null && !nqVar.d0) {
            callback.onMenuOpened(108, j87Var);
            return true;
        }
        return true;
    }

    public final Set B() {
        Set unmodifiableSet;
        synchronized (((HashSet) this.b)) {
            unmodifiableSet = DesugarCollections.unmodifiableSet((HashSet) this.b);
        }
        return unmodifiableSet;
    }

    @Override
    public final void B0() {
        byte b = this.a;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        nm.i3(new xe(this, i, (byte) 7), 50L);
    }

    public final mj2 D() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (mj2 mj2Var : ((LinkedHashMap) this.b).values()) {
            arrayList.add(mj2Var.b);
            arrayList2.add(mj2Var.c);
            arrayList3.add(mj2Var.d);
            arrayList4.add(mj2Var.e);
        }
        int[][] iArr = (int[][]) arrayList.toArray(new int[arrayList.size()]);
        long j = 0;
        for (int[] iArr2 : iArr) {
            j += iArr2.length;
        }
        int i = (int) j;
        if (j == i) {
            z = true;
        } else {
            z = false;
        }
        evh.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new mj2(iArr3, frh.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), frh.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), frh.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final void G0(Object obj) {
        zk0 zk0Var = (zk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (zk0Var.S()) {
                zk0Var.X(zk0Var.q(2131689614));
            }
            kl0 kl0Var = zk0Var.p0;
            if (!kl0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = kl0Var.b;
                if (executor == null) {
                    executor = new xk0((byte) 1);
                }
                executor.execute(new qk0(zk0Var, (byte) 0));
            }
            kl0 kl0Var2 = zk0Var.p0;
            hq7 hq7Var = kl0Var2.s;
            if (hq7Var == null) {
                hq7Var = new hq7();
                kl0Var2.s = hq7Var;
            }
            kl0.f(hq7Var, Boolean.FALSE);
        }
    }

    public final void J(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object K(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    @Override
    public final void K0(Object obj) {
        switch (this.a) {
            case 15:
                return;
            default:
                zf2 zf2Var = new zf2(obj, null, true, (byte) 3);
                hg2 hg2Var = (hg2) this.b;
                zf2Var.a2 = hg2Var.X1;
                zf2Var.p1(hg2Var.t1.a());
                zf2Var.N1 = new bg2(this, (byte) 1);
                hg2Var.M0(zf2Var);
                return;
        }
    }

    @Override
    public final boolean K1() {
        switch (this.a) {
            case 15:
                return false;
            default:
                System.currentTimeMillis();
                return true;
        }
    }

    public final void N() {
        ((dz0) this.b).q0 = false;
    }

    @Override
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b = this.a;
    }

    public final void O(tm1 tm1Var) {
        ((dz0) this.b).J0 = tm1Var;
    }

    public final void P() {
        ((dz0) this.b).show();
    }

    public final void Q(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        if (!(serviceConnection instanceof j7i) && concurrentHashMap.containsKey(serviceConnection)) {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                }
                return;
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    public final boolean R(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((a1g.a(context).a.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!(serviceConnection instanceof j7i)) {
            ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
            if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
                Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
            }
            try {
                boolean bindService = context.bindService(intent, serviceConnection, i);
                if (!bindService) {
                    return false;
                }
                return bindService;
            } finally {
                concurrentHashMap.remove(serviceConnection, serviceConnection);
            }
        }
        return context.bindService(intent, serviceConnection, i);
    }

    @Override
    public final Paint.FontMetricsInt S() {
        return ((v22) this.b).Q1.getEditText().getPaint().getFontMetricsInt();
    }

    @Override
    public final void W(qzc qzcVar) {
        byte b = this.a;
    }

    @Override
    public final boolean a() {
        jj1 jj1Var = (jj1) this.b;
        if (jj1.v0(jj1Var) != null) {
            return jj1.w0(jj1Var).a();
        }
        return aje.I.o();
    }

    @Override
    public final boolean a0() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean b(nl4 nl4Var) {
        return false;
    }

    @Override
    public final void d(nj5 nj5Var, long j) {
        dc2 dc2Var = (dc2) this.b;
        dc2Var.l0(dc2Var.getMessagesController().O0(Long.valueOf(j)), nj5Var);
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        boolean z2;
        int i;
        mq mqVar;
        nq nqVar = (nq) this.b;
        j87 k = j87Var.k();
        int i2 = 0;
        if (k != j87Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            j87Var = k;
        }
        mq[] mqVarArr = nqVar.Y;
        if (mqVarArr != null) {
            i = mqVarArr.length;
        } else {
            i = 0;
        }
        while (true) {
            if (i2 < i) {
                mqVar = mqVarArr[i2];
                if (mqVar != null && mqVar.h == j87Var) {
                    break;
                }
                i2++;
            } else {
                mqVar = null;
                break;
            }
        }
        if (mqVar != null) {
            if (z2) {
                nqVar.f(mqVar.a, mqVar, k);
                nqVar.h(mqVar, true);
                return;
            }
            nqVar.h(mqVar, z);
        }
    }

    @Override
    public final Object f(fr4 fr4Var, uy2 uy2Var) {
        Object f2 = ((dy3) this.b).f(new z93(fr4Var, (byte) 0), uy2Var);
        if (f2 == qz2.a) {
            return f2;
        }
        return j4f.a;
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final CharSequence getContentDescription() {
        j40 j40Var = (j40) this.b;
        return ki6.a0("AccDescrPlayerDuration", null, 2131754801, ki6.G(j40Var.v2 / 60, "Minutes", new Object[0]) + ' ' + ki6.G(j40Var.v2 % 60, "Seconds", new Object[0]), ki6.G(j40Var.w2 / 60, "Minutes", new Object[0]) + ' ' + ki6.G(j40Var.w2 % 60, "Seconds", new Object[0]));
    }

    @Override
    public final boolean h(long j, int i, int i2, int i3, nkb nkbVar) {
        da1 da1Var = (da1) this.b;
        if (da1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= da1Var.b.getChildCount()) {
                    break;
                }
                View childAt = da1Var.b.getChildAt(i4);
                if (childAt instanceof aa1) {
                    aa1 aa1Var = (aa1) childAt;
                    if (aa1Var.n != null) {
                        for (int i5 = 0; i5 < aa1Var.n.size(); i5++) {
                            ArrayList arrayList = ((ba1) aa1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = aa1Var.n.keyAt(i5);
                                da1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) aa1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    nkbVar.c = imageReceiver;
                                    ag0 ag0Var = da1Var.m0;
                                    if (ag0Var == null) {
                                        ag0Var = new ag0(this, (byte) 27);
                                        da1Var.m0 = ag0Var;
                                    }
                                    nkbVar.e = ag0Var;
                                    nkbVar.a = aa1Var;
                                    nkbVar.g = da1Var.fragmentView;
                                    nkbVar.h = nm.M(36.0f);
                                    nkbVar.i = da1Var.fragmentView.getBottom();
                                    nkbVar.b = null;
                                    return true;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    @Override
    public final boolean j(j87 j87Var, MenuItem menuItem) {
        f9 f9Var = ((ActionMenuView) this.b).T;
        if (f9Var != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((x6b) f9Var).b).d0.c).iterator();
            while (it.hasNext()) {
                if (((uu4) it.next()).a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public final void k(o1 o1Var) {
        switch (this.a) {
            case 15:
                yv7.f(x51.n0((x51) this.b)).d(o1Var);
                return;
            default:
                o1Var.run();
                return;
        }
    }

    @Override
    public final void m(xa7 xa7Var) {
        tq2 tq2Var = (tq2) this.b;
        tq2Var.s1.presentFragment(p5a.M(tq2Var.a, xa7Var));
        tq2Var.dismiss();
    }

    @Override
    public final void n(j87 j87Var) {
        afe afeVar = ((ActionMenuView) this.b).O;
        if (afeVar != null) {
            afeVar.n(j87Var);
        }
    }

    @Override
    public final void o(boolean z, float f2) {
        if (z) {
            MediaController.x().f0(MediaController.x().y0, f2);
        }
        xa7 xa7Var = MediaController.x().y0;
        if (xa7Var != null && xa7Var.V3()) {
            ((j40) this.b).S0(xa7Var, false);
        }
    }

    @Override
    public final boolean p() {
        return false;
    }

    @Override
    public final void p0() {
        byte b = this.a;
    }

    @Override
    public final boolean q() {
        return false;
    }

    public final void r(mj2 mj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.b;
        long[] jArr = mj2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(mj2Var.e[0]), mj2Var);
        }
    }

    @Override
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        switch (this.a) {
            case 15:
                return;
            default:
                hg2 hg2Var = (hg2) this.b;
                try {
                    HashMap<Object, Object> selectedPhotos = hg2Var.Q1.s1.getSelectedPhotos();
                    if (!selectedPhotos.isEmpty()) {
                        uu6 uu6Var = (uu6) selectedPhotos.values().iterator().next();
                        String str = uu6Var.h;
                        if (str == null) {
                            str = uu6Var.I;
                        }
                        if (str != null) {
                            File B = og4.B(4);
                            File file = new File(B, Utilities.b.nextInt() + ".jpg");
                            Point f1 = nm.f1();
                            Bitmap H = xt5.H(str, null, (float) f1.x, (float) f1.y, true);
                            H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                            zf2 zf2Var = new zf2(new rtf(file, file, ""), H, false, (byte) 2);
                            zf2Var.a2 = hg2Var.X1;
                            zf2Var.K1 = false;
                            zf2Var.J1 = false;
                            zf2Var.s1 = 0.2f;
                            zf2Var.p1(hg2Var.t1.a());
                            zf2Var.N1 = new bg2(this, (byte) 0);
                            hg2Var.M0(zf2Var);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    tg4.g(th, true);
                    return;
                }
        }
    }

    @Override
    public final void s(long j, int i, le8 le8Var) {
        da1 da1Var = (da1) this.b;
        if (da1Var.b == null) {
            le8Var.run();
        }
        da1Var.b.post(le8Var);
    }

    @Override
    public final void t(boolean z) {
        jj1 jj1Var = (jj1) this.b;
        if (jj1.x0(jj1Var) instanceof ij1) {
            jj1 jj1Var2 = ((ij1) jj1.y0(jj1Var)).a;
            jj1Var2.N = !jj1Var2.N;
            jj1Var2.s1();
            jj1Var2.o1(false);
        }
        jj1Var.j1(a(), false);
        jj1Var.o1(false);
    }

    @Override
    public final Task then(Object obj) {
        nja njaVar = (nja) obj;
        s03 s03Var = ((q03) this.b).e;
        if (njaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        n03 n03Var = s03.r;
        return Tasks.whenAll(s03Var.h(), s03Var.m.h((d23) s03Var.e.b, null));
    }

    public final void u(gl0 gl0Var, fl0 fl0Var) {
        cv4 cv4Var = (cv4) this.b;
        if (cv4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (cv4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            cv4 cv4Var2 = (cv4) this.b;
            zk0 zk0Var = (zk0) cv4Var2.D("androidx.biometric.BiometricFragment");
            if (zk0Var == null) {
                zk0Var = new zk0();
                jf0 jf0Var = new jf0(cv4Var2);
                jf0Var.f(0, zk0Var, "androidx.biometric.BiometricFragment");
                jf0Var.e(true, true);
                cv4Var2.A(true);
                cv4Var2.E();
            }
            cu4 k = zk0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            zk0Var.p0.d = gl0Var;
            int a = rqg.a(gl0Var, fl0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && fl0Var == null) {
                zk0Var.p0.e = tfh.a();
            } else {
                zk0Var.p0.e = fl0Var;
            }
            boolean R = zk0Var.R();
            kl0 kl0Var = zk0Var.p0;
            if (R) {
                kl0Var.i = zk0Var.q(2131689577);
            } else {
                kl0Var.i = null;
            }
            if (zk0Var.R() && new dl0(new cl0(k)).a(255) != 0) {
                zk0Var.p0.l = true;
                zk0Var.T();
            } else if (zk0Var.p0.n) {
                zk0Var.o0.postDelayed(new yk0(zk0Var), 600L);
            } else {
                zk0Var.Y();
            }
        }
    }

    @Override
    public final void w0(int i, int i2, CharSequence charSequence, boolean z) {
        v22 v22Var = (v22) this.b;
        if (v22Var.j0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(v22Var.j0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                nz3.l(spannableStringBuilder, v22Var.j0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            v22Var.j0().setText(spannableStringBuilder);
            v22Var.j0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    public final LongSparseArray z(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.b).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    private final void E() {
    }

    private final void F() {
    }

    private final void H() {
    }

    private final void I() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void y() {
    }

    private final void G(Object obj) {
    }

    private final void w(qzc qzcVar) {
    }

    private final void x(qzc qzcVar) {
    }

    @Override
    public final void H0(String str) {
    }

    @Override
    public final void c(boolean z) {
    }

    @Override
    public final void f0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void i(xa7 xa7Var, View view, int i) {
    }

    @Override
    public final void r0(frb frbVar, boolean z, int i) {
    }

    public i75(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public i75(q03 q03Var, String str) {
        this.a = (byte) 26;
        this.b = q03Var;
    }

    public i75(LaunchActivity launchActivity, Executor executor, yrg yrgVar) {
        this.a = (byte) 12;
        if (launchActivity == null) {
            ji6.l("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            cv4 s = launchActivity.s();
            kl0 kl0Var = (kl0) new ph8(launchActivity).K1(kl0.class);
            this.b = s;
            kl0Var.b = executor;
            kl0Var.c = yrgVar;
        } else {
            ji6.l("Executor must not be null.");
            throw null;
        }
    }

    public i75(Context context, wie wieVar) {
        this.a = (byte) 14;
        dz0 dz0Var = new dz0(1, wieVar, context, false);
        this.b = dz0Var;
        dz0Var.D();
    }

    private final void L(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void M(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void v(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
