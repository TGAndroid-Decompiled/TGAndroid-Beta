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
public final class pn6 extends twa implements ov7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final hb9 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final eb9 Q;
    public final eb9 R;
    public final eb9 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final eb9 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final lm2 f;
    public boolean f0;
    public boolean g0;
    public final ol6 h;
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
    public final hb9 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final cn6 u0;
    public final lo6 v0;
    public final nn6 w;
    public final xl6 x;
    public final nn6 y;

    public pn6(defpackage.lo6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.<init>(lo6, android.content.Context, int):void");
    }

    public static void p(eb9 eb9Var) {
        if (eb9Var != null) {
            eb9Var.M(eyb.v0(null, eyb.J9, false), "Bubble");
            int i = eyb.A6;
            eb9Var.M(eyb.v0(null, i, false), "Phone");
            eb9Var.M(eyb.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        nn6 nn6Var = this.y;
        if (nn6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (nn6Var.getAlpha() != f) {
                nn6Var.animate().cancel();
                nn6Var.animate().alpha(f).setDuration(150L).start();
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
        lo6 lo6Var = this.v0;
        if (lo6Var.G != 0) {
            lo6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            lo6Var.L1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
            String M0 = ii6.M0(2131751222, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(ii6.a0("EditNumberInfo", null, 2131751221, this.b));
            alertDialog$Builder.j(ii6.M0(2131752000, null), null);
            alertDialog$Builder.g(ii6.M0(2131751294, null), new en6(this, (byte) 0));
            lo6Var.showDialog(deVar);
            return false;
        } else {
            this.g0 = false;
            x(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) lo6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new eh2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = sv7.l4;
            byte b = this.i0;
            if (b == 15) {
                sv7.e().n(this, i3);
            } else if (b == 2) {
                bm.B3(false);
                sv7.e().n(this, i3);
            } else if (b == 3) {
                bm.A3(false);
                sv7.e().n(this, sv7.m4);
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
            lm2 lm2Var = this.f;
            if (lm2Var.f != null) {
                if (i == sv7.l4) {
                    lm2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == sv7.m4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (bm.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            bm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        hoa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void f() {
        int i = sv7.l4;
        byte b = this.i0;
        if (b == 15) {
            sv7.e().n(this, i);
        } else if (b == 2) {
            bm.B3(false);
            sv7.e().n(this, i);
        } else if (b == 3) {
            bm.A3(false);
            sv7.e().n(this, sv7.m4);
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
            return ii6.M0(2131742284, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        lo6 lo6Var = this.v0;
        int i4 = lo6Var.a;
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
        lm2 lm2Var = this.f;
        if (str == null) {
            str = lm2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            lo6.F1(lm2Var, false);
            return;
        }
        int i6 = lo6Var.a;
        if (i6 < 1 || i6 > 4 || !lm2Var.e) {
            this.g0 = true;
            int i7 = sv7.l4;
            byte b = this.i0;
            if (b == 15) {
                sv7.e().n(this, i7);
            } else if (b == 2) {
                bm.B3(false);
                sv7.e().n(this, i7);
            } else if (b == 3) {
                sv7.e().n(this, sv7.m4);
            }
            this.f0 = false;
            byte b2 = lo6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    lm2Var.e = true;
                    for (zm2 zm2Var : lm2Var.f) {
                        zm2Var.C(0.0f);
                    }
                    i3 = ((e) lo6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new dn6(this, tL_auth_signIn, (byte) 0), 10));
                    lo6Var.M1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                lm2Var.e = true;
                zm2[] zm2VarArr = lm2Var.f;
                int length = zm2VarArr.length;
                while (i5 < length) {
                    zm2VarArr[i5].C(0.0f);
                    i5++;
                }
                i2 = ((e) lo6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new s75(this, (byte) 8), 2));
                lo6Var.M1(true, true);
                return;
            }
            this.d = lo6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            lm2Var.e = true;
            zm2[] zm2VarArr2 = lm2Var.f;
            int length2 = zm2VarArr2.length;
            while (i5 < length2) {
                zm2VarArr2[i5].C(0.0f);
                i5++;
            }
            i = ((e) lo6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new oz3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        eb9 eb9Var = this.a;
        if (eb9Var != null) {
            eb9Var.I(0);
        }
        bm.g3(new cn6(this, (byte) 0), lo6.C0);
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
            lm2 lm2Var = this.f;
            if (lm2Var.f != null) {
                lm2Var.setText(string2);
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
            bundle.putBundle(qs9.j(b, "smsview_params_"), this.I);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lm2 lm2Var = this.f;
            zm2[] zm2VarArr = lm2Var.f;
            if (i < zm2VarArr.length) {
                lm2Var.postDelayed(new hn6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                lm2Var.postDelayed(new a86(this, runnable, (byte) 26), (zm2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        zm2[] zm2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        lm2 lm2Var = this.f;
        if (lm2Var != null && (zm2VarArr = lm2Var.f) != null) {
            for (zm2 zm2Var : zm2VarArr) {
                if (a() && !bm.D1()) {
                    z = false;
                } else {
                    z = true;
                }
                zm2Var.setShowSoftInputOnFocusCompat(z);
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
        this.V.schedule(new on6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = eyb.x6;
        nn6 nn6Var = this.w;
        gzb.X(nn6Var, i, null);
        nn6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new on6(this, (byte) 1), 0L, 1000L);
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
            cg4.g(e, true);
        }
    }

    public final void t() {
        nn6 nn6Var = this.w;
        int i = eyb.x6;
        gzb.X(nn6Var, i, null);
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
            cg4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = eyb.A6;
        } else {
            i = eyb.x6;
        }
        int v0 = eyb.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(eyb.v0(null, eyb.J9, false));
        int i2 = eyb.A6;
        this.r.setTextColor(eyb.v0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = eyb.s6;
            this.K.setTextColor(eyb.v0(null, i3, false));
            this.L.setTextColor(eyb.v0(null, i3, false));
            int v02 = eyb.v0(null, eyb.f6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            lo6.n1(this.M, v02, i4, mode);
            this.O = v02;
            int v03 = eyb.v0(null, i2, false);
            lo6.n1(this.N, v03, this.P, mode);
            this.P = v03;
            this.J.setTextColor(eyb.v0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        lm2 lm2Var = this.f;
        if (lm2Var != null) {
            lm2Var.invalidate();
        }
        nn6 nn6Var = this.w;
        Integer num = (Integer) nn6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(eyb.x6);
        }
        nn6Var.setTextColor(eyb.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(eyb.v0(null, eyb.k6, false));
        }
        this.F.setTextColor(eyb.v0(null, eyb.k7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            lo6 lo6Var = this.v0;
            if (!lo6Var.t0) {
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
                i = ((e) lo6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new gn6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w() {
        float f;
        lm2 lm2Var = this.f;
        try {
            lm2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            zm2[] zm2VarArr = lm2Var.f;
            if (i >= zm2VarArr.length) {
                break;
            }
            zm2VarArr[i].setText("");
            lm2Var.f[i].B(1.0f);
            i++;
        }
        xl6 xl6Var = this.x;
        if (xl6Var.getCurrentView() != this.F) {
            xl6Var.showNext();
        }
        lm2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        bm.D3(f, lm2Var, new cn6(this, (byte) 7));
        cn6 cn6Var = this.u0;
        removeCallbacks(cn6Var);
        postDelayed(cn6Var, 5000L);
        this.t0 = true;
    }

    public final void x(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            eb9 eb9Var = this.R;
            eb9Var.G(0);
            eb9Var.O(eb9Var.e[0] - 1, new cn6(this, (byte) 1));
            return;
        }
        this.v0.z1(z, true);
    }

    public final void z(int i) {
        eb9 eb9Var = this.Q;
        if (eb9Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            eb9 eb9Var2 = this.a;
            if (eb9Var2.b0 != eb9Var2.e[0] - 1) {
                eb9Var2.u0 = new hn6(this, i, (byte) 0);
                return;
            }
            eb9Var.u0 = new cn6(this, (byte) 3);
            hb9 hb9Var = this.s;
            hb9Var.setAutoRepeat(false);
            eb9Var.J(0, false, false);
            hb9Var.setAnimation(eb9Var);
            hb9Var.d();
            return;
        }
        this.v0.C1(i, true);
    }
}
