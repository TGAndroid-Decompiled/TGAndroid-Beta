package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class ghd implements lb1, ec6, rx2, nk8, jx7, s1a, q22, qjb, kd1, fd2, pj, ow3, gmc, dk4, SuccessContinuation, op4 {
    public static ghd b;
    public static final yx4 c = new yx4((byte) 1);
    public static final prf d = new prf((byte) 1);
    public Object a;

    public ghd(byte b2) {
        zsf zsfVar;
        q87 q87Var;
        switch (b2) {
            case 2:
                try {
                    zsfVar = (zsf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    zsfVar = d;
                }
                wsf wsfVar = new wsf(prf.b, zsfVar);
                Charset charset = asf.a;
                this.a = wsfVar;
                return;
            case 7:
                this.a = new AtomicInteger(0);
                return;
            case 9:
                this.a = new CopyOnWriteArrayList();
                return;
            case 22:
                this.a = new LinkedHashMap();
                return;
            default:
                f39 f39Var = f39.c;
                try {
                    q87Var = (q87) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    q87Var = c;
                }
                q87[] q87VarArr = {yx4.b, q87Var};
                ?? obj = new Object();
                obj.a = q87VarArr;
                Charset charset2 = tv5.a;
                this.a = obj;
                return;
        }
    }

    public static synchronized ghd c1(Context context) {
        ghd e1;
        synchronized (ghd.class) {
            e1 = e1(context.getApplicationContext());
        }
        return e1;
    }

    public static synchronized ghd e1(Context context) {
        ghd ghdVar;
        String e;
        synchronized (ghd.class) {
            ghd ghdVar2 = b;
            ghdVar = ghdVar2;
            if (ghdVar2 == null) {
                ?? obj = new Object();
                hcb a = hcb.a(context);
                obj.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(hcb.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = obj;
                ghdVar = obj;
            }
        }
        return ghdVar;
    }

    @Override
    public final boolean A0() {
        return false;
    }

    @Override
    public final void B(long j, int i, gc8 gc8Var) {
        k91 k91Var = (k91) this.a;
        if (k91Var.b == null) {
            gc8Var.run();
        }
        k91Var.b.post(gc8Var);
    }

    @Override
    public final boolean B1(pm pmVar) {
        return false;
    }

    @Override
    public final boolean C(String str, eb1 eb1Var) {
        return false;
    }

    @Override
    public final void C0(Object obj) {
        ak0 ak0Var = (ak0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (ak0Var.S()) {
                ak0Var.X(ak0Var.q(2131689614));
            }
            lk0 lk0Var = ak0Var.m0;
            if (!lk0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = lk0Var.b;
                if (executor == null) {
                    executor = new yj0((byte) 1);
                }
                executor.execute(new rj0(ak0Var, (byte) 0));
            }
            lk0 lk0Var2 = ak0Var.m0;
            do7 do7Var = lk0Var2.s;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var2.s = do7Var;
            }
            lk0.f(do7Var, Boolean.FALSE);
        }
    }

    @Override
    public final boolean E(ld2 ld2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void E0(hj2 hj2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = hj2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(hj2Var.e[0]), hj2Var);
        }
    }

    public final void F0(hk0 hk0Var, gk0 gk0Var) {
        mt4 mt4Var = (mt4) this.a;
        if (mt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (mt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            mt4 mt4Var2 = (mt4) this.a;
            ak0 ak0Var = (ak0) mt4Var2.D("androidx.biometric.BiometricFragment");
            if (ak0Var == null) {
                ak0Var = new ak0();
                ie0 ie0Var = new ie0(mt4Var2);
                ie0Var.f(0, ak0Var, "androidx.biometric.BiometricFragment");
                ie0Var.e(true, true);
                mt4Var2.A(true);
                mt4Var2.E();
            }
            ls4 k = ak0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            ak0Var.m0.d = hk0Var;
            int a = t0e.a(hk0Var, gk0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && gk0Var == null) {
                ak0Var.m0.e = hoe.a();
            } else {
                ak0Var.m0.e = gk0Var;
            }
            boolean R = ak0Var.R();
            lk0 lk0Var = ak0Var.m0;
            if (R) {
                lk0Var.i = ak0Var.q(2131689577);
            } else {
                lk0Var.i = null;
            }
            if (ak0Var.R() && new ek0(new dk0(k, (byte) 0)).a(255) != 0) {
                ak0Var.m0.l = true;
                ak0Var.T();
            } else if (ak0Var.m0.n) {
                ak0Var.l0.postDelayed(new zj0(ak0Var), 600L);
            } else {
                ak0Var.Y();
            }
        }
    }

    public final float G0(zk4 zk4Var, zk4 zk4Var2) {
        int i = (int) zk4Var.b;
        int i2 = (int) zk4Var2.b;
        float a1 = a1((int) zk4Var.a, i, (int) zk4Var2.a, i2);
        float a12 = a1((int) zk4Var2.a, i2, (int) zk4Var.a, i);
        if (Float.isNaN(a1)) {
            return a12 / 7.0f;
        }
        if (Float.isNaN(a12)) {
            return a1 / 7.0f;
        }
        return (a1 + a12) / 14.0f;
    }

    @Override
    public final boolean H0(ld2 ld2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void I(int i, int i2) {
        ((yd9) this.a).p(i, i2);
    }

    public final tj I0(float f, float f2, int i, int i2) {
        int i3;
        tj b2;
        tj b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        qk0 qk0Var = (qk0) this.a;
        int min = Math.min(qk0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(qk0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                qk0 qk0Var2 = (qk0) this.a;
                uj ujVar = new uj(qk0Var2, max, max2, min, min2, f);
                int i5 = ujVar.e;
                int i6 = ujVar.c;
                int i7 = i5 + i6;
                int i8 = ujVar.f;
                int i9 = (i8 / 2) + ujVar.d;
                int[] iArr = new int[3];
                for (int i10 = 0; i10 < i8; i10++) {
                    if ((i10 & 1) == 0) {
                        i3 = (i10 + 1) / 2;
                    } else {
                        i3 = -((i10 + 1) / 2);
                    }
                    int i11 = i3 + i9;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i12 = i6;
                    while (i12 < i7 && !qk0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (qk0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (ujVar.a(iArr) && (b3 = ujVar.b(i11, i12, iArr)) != null) {
                                    return b3;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i13 = 1;
                            } else {
                                i13++;
                                iArr[i13] = iArr[i13] + 1;
                            }
                        } else {
                            if (i13 == 1) {
                                i13++;
                            }
                            iArr[i13] = iArr[i13] + 1;
                        }
                        i12++;
                    }
                    if (ujVar.a(iArr) && (b2 = ujVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = ujVar.b;
                if (!arrayList.isEmpty()) {
                    return (tj) arrayList.get(0);
                }
                throw bt7.a();
            }
            throw bt7.a();
        }
        throw bt7.a();
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final qk8 K1() {
        return null;
    }

    public final int M0(boolean z) {
        int i;
        int i2;
        String str;
        w22 w22Var = (w22) this.a;
        if (w22Var.o()) {
            i = w22Var.C3;
        } else {
            i = w22Var.B3;
        }
        if (i <= 0) {
            SharedPreferences d1 = kh7.d1();
            if (w22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, pl.M(200.0f));
        }
        int i3 = i + w22Var.T.e;
        if (z) {
            i3 += pl.M(200.0f);
        }
        int i4 = w22Var.h0;
        if (i4 > 0) {
            pw3 j0 = w22Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(pl.M(100.0f), Math.min(i3, ((i4 - w22Var.T.c) - w22Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final String N0(ld2 ld2Var) {
        return null;
    }

    @Override
    public final int O() {
        return 0;
    }

    public final hj2 P0() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (hj2 hj2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(hj2Var.b);
            arrayList2.add(hj2Var.c);
            arrayList3.add(hj2Var.d);
            arrayList4.add(hj2Var.e);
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
        q4f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new hj2(iArr3, h1f.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), h1f.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), h1f.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final int Q(ld2 ld2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(ld2 ld2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final kw1 S() {
        return null;
    }

    public final void S0() {
        ((ly0) this.a).n0 = false;
    }

    @Override
    public final boolean S1(e97 e97Var) {
        return true;
    }

    @Override
    public final String V() {
        return null;
    }

    public final void V0(km1 km1Var) {
        ((ly0) this.a).G0 = km1Var;
    }

    public final void W0() {
        ((ly0) this.a).show();
    }

    @Override
    public final boolean W1(ld2 ld2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void X(int i, int i2) {
        ((yd9) this.a).q(i, i2);
    }

    @Override
    public final boolean X1(ld2 ld2Var) {
        return false;
    }

    public final float Y0(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        ghd ghdVar;
        int i13;
        boolean z3 = true;
        if (Math.abs(i4 - i2) > Math.abs(i3 - i)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i14 = 2;
        int i15 = (-abs) / 2;
        int i16 = -1;
        if (i5 < i7) {
            i9 = 1;
        } else {
            i9 = -1;
        }
        if (i6 < i8) {
            i16 = 1;
        }
        int i17 = i7 + i9;
        int i18 = i5;
        int i19 = i6;
        int i20 = 0;
        while (true) {
            if (i18 != i17) {
                if (z) {
                    i12 = i18;
                    i11 = i19;
                } else {
                    i11 = i18;
                    i12 = i19;
                }
                boolean z4 = z;
                if (i20 == z3) {
                    z2 = z3;
                    i13 = abs;
                    ghdVar = this;
                } else {
                    z2 = false;
                    ghdVar = this;
                    i13 = abs;
                }
                if (z2 == ((qk0) ghdVar.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return o1f.b(i18, i19, i5, i6);
                    }
                    i20++;
                }
                i15 += abs2;
                if (i15 > 0) {
                    if (i19 == i8) {
                        i10 = 2;
                        break;
                    }
                    i19 += i16;
                    i15 -= i13;
                }
                i18 += i9;
                abs = i13;
                z = z4;
                z3 = true;
                i14 = 2;
            } else {
                i10 = i14;
                break;
            }
        }
        if (i20 == i10) {
            return o1f.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(ld2 ld2Var) {
        return null;
    }

    public final float a1(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        qk0 qk0Var = (qk0) this.a;
        float Y0 = Y0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = qk0Var.a;
            if (i5 >= i7) {
                int i8 = i7 - 1;
                f = ((i7 - 1) - i) / (i5 - i);
                i5 = i8;
            } else {
                f = 1.0f;
            }
        }
        float f3 = i2;
        int i9 = (int) (f3 - ((i4 - i2) * f));
        if (i9 < 0) {
            f2 = f3 / (i2 - i9);
        } else {
            int i10 = qk0Var.b;
            if (i9 >= i10) {
                f2 = ((i10 - 1) - i2) / (i9 - i2);
                i6 = i10 - 1;
            } else {
                i6 = i9;
                f2 = 1.0f;
            }
        }
        return (Y0(i, i2, (int) (((i5 - i) * f2) + i), i6) + Y0) - 1.0f;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        jp0 jp0Var = ((cp0) this.a).d;
        jp0Var.e0 = i;
        jp0Var.J0(true);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final synchronized void d1() {
        hcb hcbVar = (hcb) this.a;
        ReentrantLock reentrantLock = hcbVar.a;
        reentrantLock.lock();
        hcbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean f(wj4 wj4Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void h() {
        a.t();
        boolean z = e21.a;
        a.q();
        l11.u(((ug1) this.a).n.getParentActivity(), e21.g);
    }

    @Override
    public final void i0(e97 e97Var) {
        oq2 oq2Var = (oq2) this.a;
        oq2Var.p1.presentFragment(g4a.L(oq2Var.a, e97Var));
        oq2Var.dismiss();
    }

    @Override
    public final void invalidate() {
        ((ld2) ((cd2) this.a).b).invalidate();
    }

    @Override
    public final boolean j1() {
        return false;
    }

    @Override
    public final Object k(pp4 pp4Var, wy2 wy2Var) {
        Object k = ((nm4) this.a).k(new y93(pp4Var, (byte) 0), wy2Var);
        if (k == sz2.a) {
            return k;
        }
        return vgc.a;
    }

    @Override
    public final boolean k0(ld2 ld2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(e97 e97Var) {
        return cq1.a(e97Var);
    }

    @Override
    public final boolean k2(int i) {
        return false;
    }

    @Override
    public final boolean l1(ld2 ld2Var, int i) {
        return false;
    }

    @Override
    public final boolean l2(ld2 ld2Var, e97 e97Var) {
        return false;
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, rjb rjbVar) {
        k91 k91Var = (k91) this.a;
        if (k91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= k91Var.b.getChildCount()) {
                    break;
                }
                View childAt = k91Var.b.getChildAt(i4);
                if (childAt instanceof h91) {
                    h91 h91Var = (h91) childAt;
                    if (h91Var.n != null) {
                        for (int i5 = 0; i5 < h91Var.n.size(); i5++) {
                            ArrayList arrayList = ((i91) h91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = h91Var.n.keyAt(i5);
                                k91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) h91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    rjbVar.c = imageReceiver;
                                    bh0 bh0Var = k91Var.j0;
                                    if (bh0Var == null) {
                                        bh0Var = new bh0(this, (byte) 25);
                                        k91Var.j0 = bh0Var;
                                    }
                                    rjbVar.e = bh0Var;
                                    rjbVar.a = h91Var;
                                    rjbVar.g = k91Var.fragmentView;
                                    rjbVar.h = pl.M(36.0f);
                                    rjbVar.i = k91Var.fragmentView.getBottom();
                                    rjbVar.b = null;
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
    public final ntb n2() {
        return null;
    }

    @Override
    public final void o(p1 p1Var) {
        rt7.f(f51.f0((f51) this.a)).d(p1Var);
    }

    @Override
    public final boolean o0(ld2 ld2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void q(e97 e97Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.M0(true);
        }
    }

    @Override
    public final void s(int i, int i2) {
        ((yd9) this.a).j(i, i2);
    }

    @Override
    public final boolean s0(ld2 ld2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final Task then(Object obj) {
        bia biaVar = (bia) obj;
        u03 u03Var = ((s03) this.a).e;
        if (biaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        p03 p03Var = u03.r;
        return Tasks.whenAll(u03Var.h(), u03Var.m.h((e23) u03Var.e.b, null));
    }

    @Override
    public final void v(String str) {
        v8 v8Var = (v8) this.a;
        v8Var.finishFragment(false);
        y54 y54Var = v8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) y54Var.b;
        String str2 = LaunchActivity.C1;
        qd qdVar = new qd(3, null, launchActivity);
        qdVar.j0 = false;
        qdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new ry3(qdVar, (v8) y54Var.c, (byte) 13));
    }

    @Override
    public final boolean v0(ld2 ld2Var) {
        return false;
    }

    @Override
    public final void v1(ld2 ld2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l11.u(ld2Var.getContext(), str);
    }

    @Override
    public final TextureView w() {
        return null;
    }

    @Override
    public final void w0(int i, int i2) {
        ((yd9) this.a).n(i, i2, null);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean x0(int i, View view) {
        return false;
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((dx1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void e2() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void m2() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void A(ld2 ld2Var) {
    }

    @Override
    public final void D0(ld2 ld2Var) {
    }

    @Override
    public final void G(ld2 ld2Var) {
    }

    @Override
    public final void H1(ld2 ld2Var) {
    }

    @Override
    public final void J(e97 e97Var) {
    }

    @Override
    public final void J1(ld2 ld2Var) {
    }

    @Override
    public final void K0(ld2 ld2Var) {
    }

    @Override
    public final void O0(ld2 ld2Var) {
    }

    @Override
    public final void O1(ld2 ld2Var) {
    }

    @Override
    public final void P(ld2 ld2Var) {
    }

    @Override
    public final void R(ld2 ld2Var) {
    }

    @Override
    public final void T(e97 e97Var) {
    }

    @Override
    public final void T0(ld2 ld2Var) {
    }

    @Override
    public final void X0(ld2 ld2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(ld2 ld2Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d0(e97 e97Var) {
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void g2(ld2 ld2Var) {
    }

    @Override
    public final void i(boolean z) {
    }

    @Override
    public final void i1(ld2 ld2Var) {
    }

    @Override
    public final void j0(ld2 ld2Var) {
    }

    @Override
    public final void l(ld2 ld2Var) {
    }

    @Override
    public final void m0(sm7 sm7Var) {
    }

    @Override
    public final void o1(b97 b97Var) {
    }

    @Override
    public final void o2(ld2 ld2Var) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void w1(ld2 ld2Var) {
    }

    @Override
    public final void B0(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void J0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void N1(ld2 ld2Var, z98 z98Var) {
    }

    @Override
    public final void U(ld2 ld2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(ld2 ld2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(ld2 ld2Var, int i) {
    }

    @Override
    public final void l0(ld2 ld2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(ld2 ld2Var, boolean z) {
    }

    @Override
    public final void r1(ld2 ld2Var, int i) {
    }

    @Override
    public final void t0(ld2 ld2Var, long j) {
    }

    @Override
    public final void z1(ld2 ld2Var, gr0 gr0Var) {
    }

    @Override
    public final void F(ld2 ld2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void G1(ld2 ld2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void L0(ld2 ld2Var, float f, float f2) {
    }

    @Override
    public final void M(ld2 ld2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void b2(ld2 ld2Var, float f, float f2) {
    }

    @Override
    public final void g1(ld2 ld2Var, float f, float f2) {
    }

    @Override
    public final void j2(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n(e97 e97Var, View view, int i) {
    }

    @Override
    public final void n0(ld2 ld2Var, int i, int i2) {
    }

    @Override
    public final void s1(ld2 ld2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(ld2 ld2Var, float f, float f2) {
    }

    public ghd(Object obj) {
        this.a = obj;
    }

    public ghd(LaunchActivity launchActivity, Executor executor, l1e l1eVar) {
        if (launchActivity == null) {
            zf6.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            mt4 u = launchActivity.u();
            lk0 lk0Var = (lk0) new mc9(launchActivity).j(lk0.class);
            this.a = u;
            lk0Var.b = executor;
            lk0Var.c = l1eVar;
        } else {
            zf6.i("Executor must not be null.");
            throw null;
        }
    }

    public ghd(Context context, hvb hvbVar) {
        ly0 ly0Var = new ly0(1, hvbVar, context, false);
        this.a = ly0Var;
        ly0Var.F();
    }

    @Override
    public final void W(ld2 ld2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p(ld2 ld2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(ld2 ld2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(ld2 ld2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(ld2 ld2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(ld2 ld2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(ld2 ld2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(ld2 ld2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void u1(e97 e97Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void u0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
