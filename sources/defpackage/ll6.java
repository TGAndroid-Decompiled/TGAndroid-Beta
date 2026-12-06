package defpackage;

import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Timer;
import org.telegram.messenger.CallReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ll6 extends qua implements ut7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final g99 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final d99 Q;
    public final d99 R;
    public final d99 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final d99 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final vl2 f;
    public boolean f0;
    public boolean g0;
    public final lj6 h;
    public String h0;
    public final byte i0;
    public int j0;
    public int k0;
    public boolean l0;
    public String m0;
    public final TextView n;
    public String n0;
    public String o0;
    public int p0;
    public String q0;
    public final TextView r;
    public Bundle r0;
    public final g99 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final yk6 u0;
    public final im6 v0;
    public final jl6 w;
    public final uj6 x;
    public final jl6 y;

    public ll6(defpackage.im6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll6.<init>(im6, android.content.Context, int):void");
    }

    public static void p(d99 d99Var) {
        if (d99Var != null) {
            d99Var.M(svb.x0(null, svb.P9, false), "Bubble");
            int i = svb.G6;
            d99Var.M(svb.x0(null, i, false), "Phone");
            d99Var.M(svb.x0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        jl6 jl6Var = this.y;
        if (jl6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (jl6Var.getAlpha() != f) {
                jl6Var.animate().cancel();
                jl6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override
    public final boolean a() {
        if (this.i0 != 3) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b() {
        return true;
    }

    @Override
    public final boolean c(boolean z) {
        int i;
        im6 im6Var = this.v0;
        if (im6Var.G != 0) {
            im6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            im6Var.J1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
            String M0 = fg6.M0(2131751221, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = ul.U2(fg6.a0("EditNumberInfo", null, 2131751220, this.b));
            alertDialog$Builder.j(fg6.M0(2131751999, null), null);
            alertDialog$Builder.g(fg6.M0(2131751293, null), new al6(this, (byte) 0));
            im6Var.showDialog(wdVar);
            return false;
        } else {
            this.g0 = false;
            x(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) im6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new sg2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = yt7.l4;
            byte b = this.i0;
            if (b == 15) {
                yt7.e().n(this, i3);
            } else if (b == 2) {
                ul.A3(false);
                yt7.e().n(this, i3);
            } else if (b == 3) {
                ul.z3(false);
                yt7.e().n(this, yt7.m4);
            }
            this.f0 = false;
            return true;
        }
    }

    @Override
    public final void d() {
        this.g0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                if (i == yt7.l4) {
                    vl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == yt7.m4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (ul.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            ul.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        fma.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void f() {
        int i = yt7.l4;
        byte b = this.i0;
        if (b == 15) {
            yt7.e().n(this, i);
        } else if (b == 2) {
            ul.A3(false);
            yt7.e().n(this, i);
        } else if (b == 3) {
            ul.z3(false);
            yt7.e().n(this, yt7.m4);
        }
        this.f0 = false;
        t();
        s();
    }

    @Override
    public final void g() {
        Bundle bundle;
        this.l0 = false;
        this.g0 = false;
        if (this.k0 != 0 && (bundle = this.I) != null) {
            bundle.putInt("timeout", this.b0);
        }
    }

    @Override
    public String getHeaderName() {
        byte b = this.i0;
        if (b != 3 && b != 11) {
            return fg6.M0(2131742327, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        im6 im6Var = this.v0;
        int i4 = im6Var.a;
        boolean z = this.g0;
        if (i4 == 11) {
            if (z) {
                return;
            }
        } else if (!z) {
            if ((i4 < 1 || i4 > 4) && i4 != 15) {
                return;
            }
        } else {
            return;
        }
        vl2 vl2Var = this.f;
        if (str == null) {
            str = vl2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            im6.E1(vl2Var, false);
            return;
        }
        int i6 = im6Var.a;
        if (i6 < 1 || i6 > 4 || !vl2Var.e) {
            this.g0 = true;
            int i7 = yt7.l4;
            byte b = this.i0;
            if (b == 15) {
                yt7.e().n(this, i7);
            } else if (b == 2) {
                ul.A3(false);
                yt7.e().n(this, i7);
            } else if (b == 3) {
                yt7.e().n(this, yt7.m4);
            }
            this.f0 = false;
            byte b2 = im6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    vl2Var.e = true;
                    for (jm2 jm2Var : vl2Var.f) {
                        jm2Var.C(0.0f);
                    }
                    i3 = ((e) im6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new zk6(this, tL_auth_signIn, (byte) 0), 10));
                    im6Var.K1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                vl2Var.e = true;
                jm2[] jm2VarArr = vl2Var.f;
                int length = jm2VarArr.length;
                while (i5 < length) {
                    jm2VarArr[i5].C(0.0f);
                    i5++;
                }
                i2 = ((e) im6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new v55(this, (byte) 8), 2));
                im6Var.K1(true, true);
                return;
            }
            this.d = im6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            vl2Var.e = true;
            jm2[] jm2VarArr2 = vl2Var.f;
            int length2 = jm2VarArr2.length;
            while (i5 < length2) {
                jm2VarArr2[i5].C(0.0f);
                i5++;
            }
            i = ((e) im6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new vy3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        d99 d99Var = this.a;
        if (d99Var != null) {
            d99Var.I(0);
        }
        ul.f3(new yk6(this, (byte) 0), im6.A0);
    }

    @Override
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.i0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.I = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.o0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                vl2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.b0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.W = i2;
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.i0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.o0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.I != null) {
            bundle.putBundle(to9.k(b, "smsview_params_"), this.I);
        }
        int i = this.b0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.W;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    @Override
    public final void m(android.os.Bundle r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            vl2 vl2Var = this.f;
            jm2[] jm2VarArr = vl2Var.f;
            if (i < jm2VarArr.length) {
                vl2Var.postDelayed(new dl6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                vl2Var.postDelayed(new j86(this, runnable, (byte) 23), (jm2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        jm2[] jm2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        vl2 vl2Var = this.f;
        if (vl2Var != null && (jm2VarArr = vl2Var.f) != null) {
            for (jm2 jm2Var : jm2VarArr) {
                if (a() && !ul.C1()) {
                    z = false;
                } else {
                    z = true;
                }
                jm2Var.setShowSoftInputOnFocusCompat(z);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.u0);
    }

    public final void q() {
        if (this.V != null) {
            return;
        }
        this.c0 = 15000;
        int i = this.b0;
        if (i > 15000) {
            this.c0 = i;
        }
        this.V = new Timer();
        this.e0 = System.currentTimeMillis();
        this.V.schedule(new kl6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = svb.D6;
        jl6 jl6Var = this.w;
        qwb.X(jl6Var, i, null);
        jl6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new kl6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.a0) {
                Timer timer = this.V;
                if (timer != null) {
                    timer.cancel();
                    this.V = null;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void t() {
        jl6 jl6Var = this.w;
        int i = svb.D6;
        qwb.X(jl6Var, i, null);
        this.w.setTag(2131296388, Integer.valueOf(i));
        try {
            synchronized (this.a0) {
                Timer timer = this.U;
                if (timer != null) {
                    timer.cancel();
                    this.U = null;
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = svb.G6;
        } else {
            i = svb.D6;
        }
        int x0 = svb.x0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(x0);
        textView.setLinkTextColor(svb.x0(null, svb.P9, false));
        int i2 = svb.G6;
        this.r.setTextColor(svb.x0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = svb.y6;
            this.K.setTextColor(svb.x0(null, i3, false));
            this.L.setTextColor(svb.x0(null, i3, false));
            int x02 = svb.x0(null, svb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            im6.m1(this.M, x02, i4, mode);
            this.O = x02;
            int x03 = svb.x0(null, i2, false);
            im6.m1(this.N, x03, this.P, mode);
            this.P = x03;
            this.J.setTextColor(svb.x0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        vl2 vl2Var = this.f;
        if (vl2Var != null) {
            vl2Var.invalidate();
        }
        jl6 jl6Var = this.w;
        Integer num = (Integer) jl6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(svb.D6);
        }
        jl6Var.setTextColor(svb.x0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(svb.x0(null, svb.q6, false));
        }
        this.F.setTextColor(svb.x0(null, svb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            im6 im6Var = this.v0;
            if (!im6Var.r0) {
                this.l0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.i0);
                this.g0 = true;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
                tL_auth_resendCode.phone_number = this.d;
                tL_auth_resendCode.phone_code_hash = this.c;
                i = ((e) im6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new cl6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w() {
        float f;
        vl2 vl2Var = this.f;
        try {
            vl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            jm2[] jm2VarArr = vl2Var.f;
            if (i >= jm2VarArr.length) {
                break;
            }
            jm2VarArr[i].setText("");
            vl2Var.f[i].B(1.0f);
            i++;
        }
        uj6 uj6Var = this.x;
        if (uj6Var.getCurrentView() != this.F) {
            uj6Var.showNext();
        }
        vl2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        ul.C3(f, vl2Var, new yk6(this, (byte) 7));
        yk6 yk6Var = this.u0;
        removeCallbacks(yk6Var);
        postDelayed(yk6Var, 5000L);
        this.t0 = true;
    }

    public final void x(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            d99 d99Var = this.R;
            d99Var.G(0);
            d99Var.O(d99Var.e[0] - 1, new yk6(this, (byte) 1));
            return;
        }
        this.v0.y1(z, true);
    }

    public final void z(int i) {
        d99 d99Var = this.Q;
        if (d99Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            d99 d99Var2 = this.a;
            if (d99Var2.b0 != d99Var2.e[0] - 1) {
                d99Var2.u0 = new dl6(this, i, (byte) 0);
                return;
            }
            d99Var.u0 = new yk6(this, (byte) 3);
            g99 g99Var = this.s;
            g99Var.setAutoRepeat(false);
            d99Var.J(0, false, false);
            g99Var.setAnimation(d99Var);
            g99Var.d();
            return;
        }
        this.v0.B1(i, true);
    }
}
