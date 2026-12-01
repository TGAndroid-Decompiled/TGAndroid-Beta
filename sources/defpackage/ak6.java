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
public final class ak6 extends yra implements gr7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final r69 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final o69 Q;
    public final o69 R;
    public final o69 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final o69 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final dl2 f;
    public boolean f0;
    public boolean g0;
    public final ai6 h;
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
    public final r69 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final nj6 u0;
    public final xk6 v0;
    public final yj6 w;
    public final ji6 x;
    public final yj6 y;

    public ak6(defpackage.xk6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak6.<init>(xk6, android.content.Context, int):void");
    }

    public static void p(o69 o69Var) {
        if (o69Var != null) {
            o69Var.L(zsb.w0(null, zsb.P9, false), "Bubble");
            int i = zsb.G6;
            o69Var.L(zsb.w0(null, i, false), "Phone");
            o69Var.L(zsb.w0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        yj6 yj6Var = this.y;
        if (yj6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (yj6Var.getAlpha() != f) {
                yj6Var.animate().cancel();
                yj6Var.animate().alpha(f).setDuration(150L).start();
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
        xk6 xk6Var = this.v0;
        if (xk6Var.G != 0) {
            xk6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            xk6Var.I1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
            String M0 = ue6.M0(2131751220, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ue6.a0("EditNumberInfo", null, 2131751219, this.b));
            alertDialog$Builder.j(ue6.M0(2131751998, null), null);
            alertDialog$Builder.g(ue6.M0(2131751292, null), new pj6(this, (byte) 0));
            xk6Var.showDialog(hdVar);
            return false;
        } else {
            this.g0 = false;
            y(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) xk6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new ag2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = kr7.j4;
            byte b = this.i0;
            if (b == 15) {
                kr7.e().n(this, i3);
            } else if (b == 2) {
                gl.z3(false);
                kr7.e().n(this, i3);
            } else if (b == 3) {
                gl.y3(false);
                kr7.e().n(this, kr7.k4);
            }
            this.f0 = false;
            return true;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            dl2 dl2Var = this.f;
            if (dl2Var.f != null) {
                if (i == kr7.j4) {
                    dl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == kr7.k4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (gl.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            gl.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        sja.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        this.g0 = false;
    }

    @Override
    public final void f() {
        int i = kr7.j4;
        byte b = this.i0;
        if (b == 15) {
            kr7.e().n(this, i);
        } else if (b == 2) {
            gl.z3(false);
            kr7.e().n(this, i);
        } else if (b == 3) {
            gl.y3(false);
            kr7.e().n(this, kr7.k4);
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
            return ue6.M0(2131742377, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        xk6 xk6Var = this.v0;
        int i4 = xk6Var.a;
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
        dl2 dl2Var = this.f;
        if (str == null) {
            str = dl2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            xk6.D1(dl2Var, false);
            return;
        }
        int i6 = xk6Var.a;
        if (i6 < 1 || i6 > 4 || !dl2Var.e) {
            this.g0 = true;
            int i7 = kr7.j4;
            byte b = this.i0;
            if (b == 15) {
                kr7.e().n(this, i7);
            } else if (b == 2) {
                gl.z3(false);
                kr7.e().n(this, i7);
            } else if (b == 3) {
                kr7.e().n(this, kr7.k4);
            }
            this.f0 = false;
            byte b2 = xk6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    dl2Var.e = true;
                    for (rl2 rl2Var : dl2Var.f) {
                        rl2Var.B(0.0f);
                    }
                    i3 = ((e) xk6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new oj6(this, tL_auth_signIn, (byte) 0), 10));
                    xk6Var.J1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                dl2Var.e = true;
                rl2[] rl2VarArr = dl2Var.f;
                int length = rl2VarArr.length;
                while (i5 < length) {
                    rl2VarArr[i5].B(0.0f);
                    i5++;
                }
                i2 = ((e) xk6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new l45(this, (byte) 8), 2));
                xk6Var.J1(true, true);
                return;
            }
            this.d = xk6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            dl2Var.e = true;
            rl2[] rl2VarArr2 = dl2Var.f;
            int length2 = rl2VarArr2.length;
            while (i5 < length2) {
                rl2VarArr2[i5].B(0.0f);
                i5++;
            }
            i = ((e) xk6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new vx3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        o69 o69Var = this.a;
        if (o69Var != null) {
            o69Var.H(0);
        }
        gl.e3(new nj6(this, (byte) 0), xk6.A0);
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
            dl2 dl2Var = this.f;
            if (dl2Var.f != null) {
                dl2Var.setText(string2);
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
            bundle.putBundle(jm9.j(b, "smsview_params_"), this.I);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            dl2 dl2Var = this.f;
            rl2[] rl2VarArr = dl2Var.f;
            if (i < rl2VarArr.length) {
                dl2Var.postDelayed(new sj6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                dl2Var.postDelayed(new c96(this, runnable, (byte) 21), (rl2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        rl2[] rl2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        dl2 dl2Var = this.f;
        if (dl2Var != null && (rl2VarArr = dl2Var.f) != null) {
            for (rl2 rl2Var : rl2VarArr) {
                if (a() && !gl.B1()) {
                    z = false;
                } else {
                    z = true;
                }
                rl2Var.setShowSoftInputOnFocusCompat(z);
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
        this.V.schedule(new zj6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = zsb.D6;
        yj6 yj6Var = this.w;
        xtb.X(yj6Var, i, null);
        yj6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new zj6(this, (byte) 1), 0L, 1000L);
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
            zd4.g(e, true);
        }
    }

    public final void t() {
        yj6 yj6Var = this.w;
        int i = zsb.D6;
        xtb.X(yj6Var, i, null);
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
            zd4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ak6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = zsb.G6;
        } else {
            i = zsb.D6;
        }
        int w0 = zsb.w0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(w0);
        textView.setLinkTextColor(zsb.w0(null, zsb.P9, false));
        int i2 = zsb.G6;
        this.r.setTextColor(zsb.w0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = zsb.y6;
            this.K.setTextColor(zsb.w0(null, i3, false));
            this.L.setTextColor(zsb.w0(null, i3, false));
            int w02 = zsb.w0(null, zsb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            xk6.l1(this.M, w02, i4, mode);
            this.O = w02;
            int w03 = zsb.w0(null, i2, false);
            xk6.l1(this.N, w03, this.P, mode);
            this.P = w03;
            this.J.setTextColor(zsb.w0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        dl2 dl2Var = this.f;
        if (dl2Var != null) {
            dl2Var.invalidate();
        }
        yj6 yj6Var = this.w;
        Integer num = (Integer) yj6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(zsb.D6);
        }
        yj6Var.setTextColor(zsb.w0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(zsb.w0(null, zsb.q6, false));
        }
        this.F.setTextColor(zsb.w0(null, zsb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            xk6 xk6Var = this.v0;
            if (!xk6Var.r0) {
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
                i = ((e) xk6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new rj6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w() {
        float f;
        dl2 dl2Var = this.f;
        try {
            dl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            rl2[] rl2VarArr = dl2Var.f;
            if (i >= rl2VarArr.length) {
                break;
            }
            rl2VarArr[i].setText("");
            dl2Var.f[i].A(1.0f);
            i++;
        }
        ji6 ji6Var = this.x;
        if (ji6Var.getCurrentView() != this.F) {
            ji6Var.showNext();
        }
        dl2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        gl.B3(f, dl2Var, new nj6(this, (byte) 7));
        nj6 nj6Var = this.u0;
        removeCallbacks(nj6Var);
        postDelayed(nj6Var, 5000L);
        this.t0 = true;
    }

    public final void y(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            o69 o69Var = this.R;
            o69Var.F(0);
            o69Var.N(o69Var.e[0] - 1, new nj6(this, (byte) 1));
            return;
        }
        this.v0.x1(z, true);
    }

    public final void z(int i) {
        o69 o69Var = this.Q;
        if (o69Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            o69 o69Var2 = this.a;
            if (o69Var2.b0 != o69Var2.e[0] - 1) {
                o69Var2.u0 = new sj6(this, i, (byte) 0);
                return;
            }
            o69Var.u0 = new nj6(this, (byte) 3);
            r69 r69Var = this.s;
            r69Var.setAutoRepeat(false);
            o69Var.I(0, false, false);
            r69Var.setAnimation(o69Var);
            r69Var.d();
            return;
        }
        this.v0.A1(i, true);
    }
}
