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
public final class vi6 extends ypa implements kp7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final t49 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final q49 Q;
    public final q49 R;
    public final q49 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final q49 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final il2 f;
    public boolean f0;
    public boolean g0;
    public final tg6 h;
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
    public final t49 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final hi6 u0;
    public final rj6 v0;
    public final si6 w;
    public final ch6 x;
    public final si6 y;

    public vi6(defpackage.rj6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi6.<init>(rj6, android.content.Context, int):void");
    }

    public static void p(q49 q49Var) {
        if (q49Var != null) {
            q49Var.L(brb.w0(null, brb.P9, false), "Bubble");
            int i = brb.G6;
            q49Var.L(brb.w0(null, i, false), "Phone");
            q49Var.L(brb.w0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        si6 si6Var = this.y;
        if (si6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (si6Var.getAlpha() != f) {
                si6Var.animate().cancel();
                si6Var.animate().alpha(f).setDuration(150L).start();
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
        rj6 rj6Var = this.v0;
        if (rj6Var.G != 0) {
            rj6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            rj6Var.J1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
            String M0 = nd6.M0(2131751196, null);
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = hm.S2(nd6.a0("EditNumberInfo", null, 2131751195, this.b));
            alertDialog$Builder.j(nd6.M0(2131751974, null), null);
            alertDialog$Builder.g(nd6.M0(2131751268, null), new ji6(this, (byte) 0));
            rj6Var.showDialog(ieVar);
            return false;
        } else {
            this.g0 = false;
            y(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) rj6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new dg2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = op7.j4;
            byte b = this.i0;
            if (b == 15) {
                op7.e().n(this, i3);
            } else if (b == 2) {
                hm.y3(false);
                op7.e().n(this, i3);
            } else if (b == 3) {
                hm.x3(false);
                op7.e().n(this, op7.k4);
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
            il2 il2Var = this.f;
            if (il2Var.f != null) {
                if (i == op7.j4) {
                    il2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == op7.k4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (hm.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            hm.T();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        rha.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        int i = op7.j4;
        byte b = this.i0;
        if (b == 15) {
            op7.e().n(this, i);
        } else if (b == 2) {
            hm.y3(false);
            op7.e().n(this, i);
        } else if (b == 3) {
            hm.x3(false);
            op7.e().n(this, op7.k4);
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
            return nd6.M0(2131742426, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        rj6 rj6Var = this.v0;
        int i4 = rj6Var.a;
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
        il2 il2Var = this.f;
        if (str == null) {
            str = il2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            rj6.E1(il2Var, false);
            return;
        }
        int i6 = rj6Var.a;
        if (i6 < 1 || i6 > 4 || !il2Var.e) {
            this.g0 = true;
            int i7 = op7.j4;
            byte b = this.i0;
            if (b == 15) {
                op7.e().n(this, i7);
            } else if (b == 2) {
                hm.y3(false);
                op7.e().n(this, i7);
            } else if (b == 3) {
                op7.e().n(this, op7.k4);
            }
            this.f0 = false;
            byte b2 = rj6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    il2Var.e = true;
                    for (vl2 vl2Var : il2Var.f) {
                        vl2Var.B(0.0f);
                    }
                    i3 = ((e) rj6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new ii6(this, tL_auth_signIn, (byte) 0), 10));
                    rj6Var.K1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                il2Var.e = true;
                vl2[] vl2VarArr = il2Var.f;
                int length = vl2VarArr.length;
                while (i5 < length) {
                    vl2VarArr[i5].B(0.0f);
                    i5++;
                }
                i2 = ((e) rj6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new o35(this, (byte) 8), 2));
                rj6Var.K1(true, true);
                return;
            }
            this.d = rj6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            il2Var.e = true;
            vl2[] vl2VarArr2 = il2Var.f;
            int length2 = vl2VarArr2.length;
            while (i5 < length2) {
                vl2VarArr2[i5].B(0.0f);
                i5++;
            }
            i = ((e) rj6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new sx3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        q49 q49Var = this.a;
        if (q49Var != null) {
            q49Var.H(0);
        }
        hm.d3(new hi6(this, (byte) 0), rj6.A0);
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
            il2 il2Var = this.f;
            if (il2Var.f != null) {
                il2Var.setText(string2);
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
            bundle.putBundle(mk9.k(b, "smsview_params_"), this.I);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            il2 il2Var = this.f;
            vl2[] vl2VarArr = il2Var.f;
            if (i < vl2VarArr.length) {
                il2Var.postDelayed(new mi6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                il2Var.postDelayed(new x56(this, runnable, (byte) 22), (vl2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        vl2[] vl2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        il2 il2Var = this.f;
        if (il2Var != null && (vl2VarArr = il2Var.f) != null) {
            for (vl2 vl2Var : vl2VarArr) {
                if (a() && !hm.A1()) {
                    z = false;
                } else {
                    z = true;
                }
                vl2Var.setShowSoftInputOnFocusCompat(z);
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
        this.V.schedule(new ui6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = brb.D6;
        si6 si6Var = this.w;
        asb.X(si6Var, i, null);
        si6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new ui6(this, (byte) 1), 0L, 1000L);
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
            fd4.g(e, true);
        }
    }

    public final void t() {
        si6 si6Var = this.w;
        int i = brb.D6;
        asb.X(si6Var, i, null);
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
            fd4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vi6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = brb.G6;
        } else {
            i = brb.D6;
        }
        int w0 = brb.w0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(w0);
        textView.setLinkTextColor(brb.w0(null, brb.P9, false));
        int i2 = brb.G6;
        this.r.setTextColor(brb.w0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = brb.y6;
            this.K.setTextColor(brb.w0(null, i3, false));
            this.L.setTextColor(brb.w0(null, i3, false));
            int w02 = brb.w0(null, brb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            rj6.m1(this.M, w02, i4, mode);
            this.O = w02;
            int w03 = brb.w0(null, i2, false);
            rj6.m1(this.N, w03, this.P, mode);
            this.P = w03;
            this.J.setTextColor(brb.w0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        il2 il2Var = this.f;
        if (il2Var != null) {
            il2Var.invalidate();
        }
        si6 si6Var = this.w;
        Integer num = (Integer) si6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(brb.D6);
        }
        si6Var.setTextColor(brb.w0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(brb.w0(null, brb.q6, false));
        }
        this.F.setTextColor(brb.w0(null, brb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            rj6 rj6Var = this.v0;
            if (!rj6Var.r0) {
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
                i = ((e) rj6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new li6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void x() {
        float f;
        il2 il2Var = this.f;
        try {
            il2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            vl2[] vl2VarArr = il2Var.f;
            if (i >= vl2VarArr.length) {
                break;
            }
            vl2VarArr[i].setText("");
            il2Var.f[i].A(1.0f);
            i++;
        }
        ch6 ch6Var = this.x;
        if (ch6Var.getCurrentView() != this.F) {
            ch6Var.showNext();
        }
        il2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        hm.A3(f, il2Var, new hi6(this, (byte) 7));
        hi6 hi6Var = this.u0;
        removeCallbacks(hi6Var);
        postDelayed(hi6Var, 5000L);
        this.t0 = true;
    }

    public final void y(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            q49 q49Var = this.R;
            q49Var.F(0);
            q49Var.N(q49Var.e[0] - 1, new hi6(this, (byte) 1));
            return;
        }
        this.v0.y1(z, true);
    }

    public final void z(int i) {
        q49 q49Var = this.Q;
        if (q49Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            q49 q49Var2 = this.a;
            if (q49Var2.b0 != q49Var2.e[0] - 1) {
                q49Var2.u0 = new mi6(this, i, (byte) 0);
                return;
            }
            q49Var.u0 = new hi6(this, (byte) 3);
            t49 t49Var = this.s;
            t49Var.setAutoRepeat(false);
            q49Var.I(0, false, false);
            t49Var.setAnimation(q49Var);
            t49Var.d();
            return;
        }
        this.v0.B1(i, true);
    }
}
