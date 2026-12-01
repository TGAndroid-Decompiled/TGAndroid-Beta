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
public final class oed implements ya1, za6, yw2, li8, gv7, rz9, d22, ghb, xc1, sc2, gj, sv3, rjc, yi4, SuccessContinuation, lo4 {
    public static oed b;
    public static final uw4 c = new uw4((byte) 1);
    public static final xof d = new xof((byte) 1);
    public Object a;

    public oed(byte b2) {
        hqf hqfVar;
        l77 l77Var;
        switch (b2) {
            case 2:
                try {
                    hqfVar = (hqf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    hqfVar = d;
                }
                eqf eqfVar = new eqf(xof.b, hqfVar);
                Charset charset = ipf.a;
                this.a = eqfVar;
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
                d19 d19Var = d19.c;
                try {
                    l77Var = (l77) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    l77Var = c;
                }
                l77[] l77VarArr = {uw4.b, l77Var};
                ?? obj = new Object();
                obj.a = l77VarArr;
                Charset charset2 = pu5.a;
                this.a = obj;
                return;
        }
    }

    public static synchronized oed c1(Context context) {
        oed e1;
        synchronized (oed.class) {
            e1 = e1(context.getApplicationContext());
        }
        return e1;
    }

    public static synchronized oed e1(Context context) {
        oed oedVar;
        String e;
        synchronized (oed.class) {
            oed oedVar2 = b;
            oedVar = oedVar2;
            if (oedVar2 == null) {
                ?? obj = new Object();
                y9b a = y9b.a(context);
                obj.a = a;
                a.b();
                String e2 = a.e("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(e2) && (e = a.e(y9b.f("googleSignInOptions", e2))) != null) {
                    try {
                        GoogleSignInOptions.b(e);
                    } catch (JSONException unused) {
                    }
                }
                b = obj;
                oedVar = obj;
            }
        }
        return oedVar;
    }

    @Override
    public final boolean A0(long j) {
        return false;
    }

    @Override
    public final TextureView B() {
        return null;
    }

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final void C(long j, int i, ca8 ca8Var) {
        x81 x81Var = (x81) this.a;
        if (x81Var.b == null) {
            ca8Var.run();
        }
        x81Var.b.post(ca8Var);
    }

    @Override
    public final void C0(Object obj) {
        mj0 mj0Var = (mj0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (mj0Var.S()) {
                mj0Var.X(mj0Var.q(2131689614));
            }
            xj0 xj0Var = mj0Var.m0;
            if (!xj0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = xj0Var.b;
                if (executor == null) {
                    executor = new kj0((byte) 1);
                }
                executor.execute(new dj0(mj0Var, (byte) 0));
            }
            xj0 xj0Var2 = mj0Var.m0;
            bn7 bn7Var = xj0Var2.s;
            if (bn7Var == null) {
                bn7Var = new bn7();
                xj0Var2.s = bn7Var;
            }
            xj0.f(bn7Var, Boolean.FALSE);
        }
    }

    @Override
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void E0(tj0 tj0Var, sj0 sj0Var) {
        js4 js4Var = (js4) this.a;
        if (js4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (js4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            js4 js4Var2 = (js4) this.a;
            mj0 mj0Var = (mj0) js4Var2.D("androidx.biometric.BiometricFragment");
            if (mj0Var == null) {
                mj0Var = new mj0();
                ud0 ud0Var = new ud0(js4Var2);
                ud0Var.f(0, mj0Var, "androidx.biometric.BiometricFragment");
                ud0Var.e(true, true);
                js4Var2.A(true);
                js4Var2.E();
            }
            ir4 k = mj0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            mj0Var.m0.d = tj0Var;
            int a = ayd.a(tj0Var, sj0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && sj0Var == null) {
                mj0Var.m0.e = qle.a();
            } else {
                mj0Var.m0.e = sj0Var;
            }
            boolean R = mj0Var.R();
            xj0 xj0Var = mj0Var.m0;
            if (R) {
                xj0Var.i = mj0Var.q(2131689577);
            } else {
                xj0Var.i = null;
            }
            if (mj0Var.R() && new qj0(new pj0(k)).a(255) != 0) {
                mj0Var.m0.l = true;
                mj0Var.T();
            } else if (mj0Var.m0.n) {
                mj0Var.l0.postDelayed(new lj0(mj0Var), 600L);
            } else {
                mj0Var.Y();
            }
        }
    }

    public final float G0(uj4 uj4Var, uj4 uj4Var2) {
        int i = (int) uj4Var.b;
        int i2 = (int) uj4Var2.b;
        float a1 = a1((int) uj4Var.a, i, (int) uj4Var2.a, i2);
        float a12 = a1((int) uj4Var2.a, i2, (int) uj4Var.a, i);
        if (Float.isNaN(a1)) {
            return a12 / 7.0f;
        }
        if (Float.isNaN(a12)) {
            return a1 / 7.0f;
        }
        return (a1 + a12) / 14.0f;
    }

    public final kj H0(float f, float f2, int i, int i2) {
        int i3;
        kj b2;
        kj b3;
        int i4 = (int) (f2 * f);
        int max = Math.max(0, i - i4);
        ck0 ck0Var = (ck0) this.a;
        int min = Math.min(ck0Var.a - 1, i + i4) - max;
        float f3 = 3.0f * f;
        if (min >= f3) {
            int max2 = Math.max(0, i2 - i4);
            int min2 = Math.min(ck0Var.b - 1, i2 + i4) - max2;
            if (min2 >= f3) {
                ck0 ck0Var2 = (ck0) this.a;
                lj ljVar = new lj(ck0Var2, max, max2, min, min2, f);
                int i5 = ljVar.e;
                int i6 = ljVar.c;
                int i7 = i5 + i6;
                int i8 = ljVar.f;
                int i9 = (i8 / 2) + ljVar.d;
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
                    while (i12 < i7 && !ck0Var2.b(i12, i11)) {
                        i12++;
                    }
                    int i13 = 0;
                    while (i12 < i7) {
                        if (ck0Var2.b(i12, i11)) {
                            if (i13 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i13 == 2) {
                                if (ljVar.a(iArr) && (b3 = ljVar.b(i11, i12, iArr)) != null) {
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
                    if (ljVar.a(iArr) && (b2 = ljVar.b(i11, i7, iArr)) != null) {
                        return b2;
                    }
                }
                ArrayList arrayList = ljVar.b;
                if (!arrayList.isEmpty()) {
                    return (kj) arrayList.get(0);
                }
                throw uq7.a();
            }
            throw uq7.a();
        }
        throw uq7.a();
    }

    @Override
    public final boolean I(String str, ra1 ra1Var) {
        return false;
    }

    public final int I0(boolean z) {
        int i;
        int i2;
        String str;
        j22 j22Var = (j22) this.a;
        if (j22Var.o()) {
            i = j22Var.C3;
        } else {
            i = j22Var.B3;
        }
        if (i <= 0) {
            SharedPreferences d1 = fg7.d1();
            if (j22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, gl.M(200.0f));
        }
        int i3 = i + j22Var.T.e;
        if (z) {
            i3 += gl.M(200.0f);
        }
        int i4 = j22Var.h0;
        if (i4 > 0) {
            tv3 j0 = j22Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(gl.M(100.0f), Math.min(i3, ((i4 - j22Var.T.c) - j22Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final void J(int i, int i2) {
        ((yb9) this.a).p(i, i2);
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    public final ui2 K0() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (ui2 ui2Var : ((LinkedHashMap) this.a).values()) {
            arrayList.add(ui2Var.b);
            arrayList2.add(ui2Var.c);
            arrayList3.add(ui2Var.d);
            arrayList4.add(ui2Var.e);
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
        u1f.d(j, "the total number of elements (%s) in the arrays must fit in an int", z);
        int[] iArr3 = new int[i];
        int i2 = 0;
        for (int[] iArr4 : iArr) {
            System.arraycopy(iArr4, 0, iArr3, i2, iArr4.length);
            i2 += iArr4.length;
        }
        return new ui2(iArr3, pye.a((long[][]) arrayList2.toArray(new long[arrayList2.size()])), pye.a((long[][]) arrayList3.toArray(new long[arrayList3.size()])), pye.a((long[][]) arrayList4.toArray(new long[arrayList4.size()])));
    }

    @Override
    public final oi8 M1() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    public final void O0() {
        ((yx0) this.a).n0 = false;
    }

    @Override
    public final boolean O1(long j) {
        return false;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    public final void R0(yl1 yl1Var) {
        ((yx0) this.a).G0 = yl1Var;
    }

    @Override
    public final xv1 S() {
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U1(z77 z77Var) {
        return true;
    }

    @Override
    public final String V() {
        return null;
    }

    public final void W0() {
        ((yx0) this.a).show();
    }

    @Override
    public final void X(int i, int i2) {
        ((yb9) this.a).q(i, i2);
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
        oed oedVar;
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
                    oedVar = this;
                } else {
                    z2 = false;
                    oedVar = this;
                    i13 = abs;
                }
                if (z2 == ((ck0) oedVar.a).b(i11, i12)) {
                    if (i20 == 2) {
                        return wye.b(i18, i19, i5, i6);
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
            return wye.b(i17, i8, i5, i6);
        }
        return Float.NaN;
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    public final float a1(int i, int i2, int i3, int i4) {
        float f;
        float f2;
        ck0 ck0Var = (ck0) this.a;
        float Y0 = Y0(i, i2, i3, i4);
        int i5 = i - (i3 - i);
        int i6 = 0;
        if (i5 < 0) {
            f = i / (i - i5);
            i5 = 0;
        } else {
            int i7 = ck0Var.a;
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
            int i10 = ck0Var.b;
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
        wo0 wo0Var = ((po0) this.a).d;
        wo0Var.e0 = i;
        wo0Var.I0(true);
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final synchronized void d1() {
        y9b y9bVar = (y9b) this.a;
        ReentrantLock reentrantLock = y9bVar.a;
        reentrantLock.lock();
        y9bVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean f(ri4 ri4Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final void g0(int i, int i2) {
        ((yb9) this.a).n(i, i2, null);
    }

    @Override
    public final void h() {
        a.t();
        boolean z = r11.a;
        a.q();
        y01.u(((hg1) this.a).n.getParentActivity(), r11.g);
    }

    @Override
    public final void invalidate() {
        ((yc2) ((pc2) this.a).b).invalidate();
    }

    @Override
    public final boolean j0() {
        return false;
    }

    @Override
    public final Object k(mo4 mo4Var, dy2 dy2Var) {
        Object k = ((jl4) this.a).k(new f93(mo4Var, (byte) 0), dy2Var);
        if (k == zy2.a) {
            return k;
        }
        return gec.a;
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override
    public final boolean m2(int i) {
        return false;
    }

    @Override
    public final boolean n(long j, int i, int i2, int i3, hhb hhbVar) {
        x81 x81Var = (x81) this.a;
        if (x81Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= x81Var.b.getChildCount()) {
                    break;
                }
                View childAt = x81Var.b.getChildAt(i4);
                if (childAt instanceof u81) {
                    u81 u81Var = (u81) childAt;
                    if (u81Var.n != null) {
                        for (int i5 = 0; i5 < u81Var.n.size(); i5++) {
                            ArrayList arrayList = ((v81) u81Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = u81Var.n.keyAt(i5);
                                x81Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) u81Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    hhbVar.c = imageReceiver;
                                    ng0 ng0Var = x81Var.j0;
                                    if (ng0Var == null) {
                                        ng0Var = new ng0(this, (byte) 25);
                                        x81Var.j0 = ng0Var;
                                    }
                                    hhbVar.e = ng0Var;
                                    hhbVar.a = u81Var;
                                    hhbVar.g = x81Var.fragmentView;
                                    hhbVar.h = gl.M(36.0f);
                                    hhbVar.i = x81Var.fragmentView.getBottom();
                                    hhbVar.b = null;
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
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final void o(z77 z77Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.M0(true);
        }
    }

    @Override
    public final void p(p1 p1Var) {
        kr7.f(s41.e0((s41) this.a)).d(p1Var);
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final crb p2() {
        return null;
    }

    @Override
    public final void r(int i, int i2) {
        ((yb9) this.a).j(i, i2);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final Task then(Object obj) {
        bga bgaVar = (bga) obj;
        b03 b03Var = ((zz2) this.a).e;
        if (bgaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return Tasks.forResult(null);
        }
        wz2 wz2Var = b03.r;
        return Tasks.whenAll(b03Var.h(), b03Var.m.h((l13) b03Var.e.b, null));
    }

    @Override
    public final void v(String str) {
        u8 u8Var = (u8) this.a;
        u8Var.finishFragment(false);
        c54 c54Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) c54Var.b;
        String str2 = LaunchActivity.C1;
        hd hdVar = new hd(3, null, launchActivity);
        hdVar.j0 = false;
        hdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new vx3(hdVar, (u8) c54Var.c, (byte) 13));
    }

    @Override
    public final void w(z77 z77Var) {
        aq2 aq2Var = (aq2) this.a;
        aq2Var.p1.presentFragment(f2a.M(aq2Var.a, z77Var));
        aq2Var.dismiss();
    }

    @Override
    public final boolean w0(int i, View view) {
        return false;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((qw1) this.a).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void y0(ui2 ui2Var) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        long[] jArr = ui2Var.e;
        if (jArr.length > 0 && !linkedHashMap.containsKey(Long.valueOf(jArr[0]))) {
            linkedHashMap.put(Long.valueOf(ui2Var.e[0]), ui2Var);
        }
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void L() {
    }

    @Override
    public final void T0() {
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
    public final void g2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void o2() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(yc2 yc2Var) {
    }

    @Override
    public final void F0(yc2 yc2Var) {
    }

    @Override
    public final void G(yc2 yc2Var) {
    }

    @Override
    public final void J1(yc2 yc2Var) {
    }

    @Override
    public final void L1(yc2 yc2Var) {
    }

    @Override
    public final void M0(yc2 yc2Var) {
    }

    @Override
    public final void P(yc2 yc2Var) {
    }

    @Override
    public final void Q0(yc2 yc2Var) {
    }

    @Override
    public final void Q1(yc2 yc2Var) {
    }

    @Override
    public final void R(yc2 yc2Var) {
    }

    @Override
    public final void T(z77 z77Var) {
    }

    @Override
    public final void U0(yc2 yc2Var) {
    }

    @Override
    public final void X0(yc2 yc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(yc2 yc2Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void c0(z77 z77Var) {
    }

    @Override
    public final void e0(z77 z77Var) {
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void h0(String str) {
    }

    @Override
    public final void i2(yc2 yc2Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void k0(yc2 yc2Var) {
    }

    @Override
    public final void k1(yc2 yc2Var) {
    }

    @Override
    public final void l(yc2 yc2Var) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void q1(w77 w77Var) {
    }

    @Override
    public final void q2(yc2 yc2Var) {
    }

    @Override
    public final void u0(ql7 ql7Var) {
    }

    @Override
    public final void y1(yc2 yc2Var) {
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void N1(String str, String str2) {
    }

    @Override
    public final void P1(yc2 yc2Var, x78 x78Var) {
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override
    public final void s(z77 z77Var, View view, int i) {
    }

    @Override
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    public oed(Object obj) {
        this.a = obj;
    }

    public oed(LaunchActivity launchActivity, Executor executor, syd sydVar) {
        if (launchActivity == null) {
            te6.j("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            js4 u = launchActivity.u();
            xj0 xj0Var = (xj0) new tm8(launchActivity).r(xj0.class);
            this.a = u;
            xj0Var.b = executor;
            xj0Var.c = sydVar;
        } else {
            te6.j("Executor must not be null.");
            throw null;
        }
    }

    public oed(Context context, vsb vsbVar) {
        yx0 yx0Var = new yx0(1, vsbVar, context, false);
        this.a = yx0Var;
        yx0Var.G();
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
