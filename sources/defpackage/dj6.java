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
public final class dj6 extends xqa implements hq7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final s59 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final p59 Q;
    public final p59 R;
    public final p59 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final p59 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final kk2 f;
    public boolean f0;
    public boolean g0;
    public final dh6 h;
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
    public final s59 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final qi6 u0;
    public final ak6 v0;
    public final bj6 w;
    public final mh6 x;
    public final bj6 y;

    public dj6(defpackage.ak6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj6.<init>(ak6, android.content.Context, int):void");
    }

    public static void p(p59 p59Var) {
        if (p59Var != null) {
            p59Var.L(xrb.w0(null, xrb.P9, false), "Bubble");
            int i = xrb.G6;
            p59Var.L(xrb.w0(null, i, false), "Phone");
            p59Var.L(xrb.w0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        bj6 bj6Var = this.y;
        if (bj6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (bj6Var.getAlpha() != f) {
                bj6Var.animate().cancel();
                bj6Var.animate().alpha(f).setDuration(150L).start();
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
        ak6 ak6Var = this.v0;
        if (ak6Var.G != 0) {
            ak6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            ak6Var.I1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
            String M0 = xd6.M0(2131751220, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = hl.T2(xd6.a0("EditNumberInfo", null, 2131751219, this.b));
            alertDialog$Builder.j(xd6.M0(2131751998, null), null);
            alertDialog$Builder.g(xd6.M0(2131751292, null), new si6(this, (byte) 0));
            ak6Var.showDialog(idVar);
            return false;
        } else {
            this.g0 = false;
            y(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) ak6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new hf2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = lq7.j4;
            byte b = this.i0;
            if (b == 15) {
                lq7.e().n(this, i3);
            } else if (b == 2) {
                hl.z3(false);
                lq7.e().n(this, i3);
            } else if (b == 3) {
                hl.y3(false);
                lq7.e().n(this, lq7.k4);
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
            kk2 kk2Var = this.f;
            if (kk2Var.f != null) {
                if (i == lq7.j4) {
                    kk2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == lq7.k4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (hl.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            hl.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        qia.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        int i = lq7.j4;
        byte b = this.i0;
        if (b == 15) {
            lq7.e().n(this, i);
        } else if (b == 2) {
            hl.z3(false);
            lq7.e().n(this, i);
        } else if (b == 3) {
            hl.y3(false);
            lq7.e().n(this, lq7.k4);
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
            return xd6.M0(2131742377, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        ak6 ak6Var = this.v0;
        int i4 = ak6Var.a;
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
        kk2 kk2Var = this.f;
        if (str == null) {
            str = kk2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            ak6.D1(kk2Var, false);
            return;
        }
        int i6 = ak6Var.a;
        if (i6 < 1 || i6 > 4 || !kk2Var.e) {
            this.g0 = true;
            int i7 = lq7.j4;
            byte b = this.i0;
            if (b == 15) {
                lq7.e().n(this, i7);
            } else if (b == 2) {
                hl.z3(false);
                lq7.e().n(this, i7);
            } else if (b == 3) {
                lq7.e().n(this, lq7.k4);
            }
            this.f0 = false;
            byte b2 = ak6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    kk2Var.e = true;
                    for (yk2 yk2Var : kk2Var.f) {
                        yk2Var.B(0.0f);
                    }
                    i3 = ((e) ak6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new ri6(this, tL_auth_signIn, (byte) 0), 10));
                    ak6Var.J1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                kk2Var.e = true;
                yk2[] yk2VarArr = kk2Var.f;
                int length = yk2VarArr.length;
                while (i5 < length) {
                    yk2VarArr[i5].B(0.0f);
                    i5++;
                }
                i2 = ((e) ak6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new o35(this, (byte) 8), 2));
                ak6Var.J1(true, true);
                return;
            }
            this.d = ak6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            kk2Var.e = true;
            yk2[] yk2VarArr2 = kk2Var.f;
            int length2 = yk2VarArr2.length;
            while (i5 < length2) {
                yk2VarArr2[i5].B(0.0f);
                i5++;
            }
            i = ((e) ak6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new yw3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        p59 p59Var = this.a;
        if (p59Var != null) {
            p59Var.H(0);
        }
        hl.e3(new qi6(this, (byte) 0), ak6.A0);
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
            kk2 kk2Var = this.f;
            if (kk2Var.f != null) {
                kk2Var.setText(string2);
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
            bundle.putBundle(jl9.j(b, "smsview_params_"), this.I);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            kk2 kk2Var = this.f;
            yk2[] yk2VarArr = kk2Var.f;
            if (i < yk2VarArr.length) {
                kk2Var.postDelayed(new vi6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                kk2Var.postDelayed(new f66(this, runnable, (byte) 22), (yk2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        yk2[] yk2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        kk2 kk2Var = this.f;
        if (kk2Var != null && (yk2VarArr = kk2Var.f) != null) {
            for (yk2 yk2Var : yk2VarArr) {
                if (a() && !hl.B1()) {
                    z = false;
                } else {
                    z = true;
                }
                yk2Var.setShowSoftInputOnFocusCompat(z);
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
        this.V.schedule(new cj6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = xrb.D6;
        bj6 bj6Var = this.w;
        vsb.X(bj6Var, i, null);
        bj6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new cj6(this, (byte) 1), 0L, 1000L);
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
            ed4.g(e, true);
        }
    }

    public final void t() {
        bj6 bj6Var = this.w;
        int i = xrb.D6;
        vsb.X(bj6Var, i, null);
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
            ed4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = xrb.G6;
        } else {
            i = xrb.D6;
        }
        int w0 = xrb.w0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(w0);
        textView.setLinkTextColor(xrb.w0(null, xrb.P9, false));
        int i2 = xrb.G6;
        this.r.setTextColor(xrb.w0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = xrb.y6;
            this.K.setTextColor(xrb.w0(null, i3, false));
            this.L.setTextColor(xrb.w0(null, i3, false));
            int w02 = xrb.w0(null, xrb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ak6.l1(this.M, w02, i4, mode);
            this.O = w02;
            int w03 = xrb.w0(null, i2, false);
            ak6.l1(this.N, w03, this.P, mode);
            this.P = w03;
            this.J.setTextColor(xrb.w0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        kk2 kk2Var = this.f;
        if (kk2Var != null) {
            kk2Var.invalidate();
        }
        bj6 bj6Var = this.w;
        Integer num = (Integer) bj6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(xrb.D6);
        }
        bj6Var.setTextColor(xrb.w0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(xrb.w0(null, xrb.q6, false));
        }
        this.F.setTextColor(xrb.w0(null, xrb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            ak6 ak6Var = this.v0;
            if (!ak6Var.r0) {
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
                i = ((e) ak6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new ui6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void x() {
        float f;
        kk2 kk2Var = this.f;
        try {
            kk2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            yk2[] yk2VarArr = kk2Var.f;
            if (i >= yk2VarArr.length) {
                break;
            }
            yk2VarArr[i].setText("");
            kk2Var.f[i].A(1.0f);
            i++;
        }
        mh6 mh6Var = this.x;
        if (mh6Var.getCurrentView() != this.F) {
            mh6Var.showNext();
        }
        kk2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        hl.B3(f, kk2Var, new qi6(this, (byte) 7));
        qi6 qi6Var = this.u0;
        removeCallbacks(qi6Var);
        postDelayed(qi6Var, 5000L);
        this.t0 = true;
    }

    public final void y(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            p59 p59Var = this.R;
            p59Var.F(0);
            p59Var.N(p59Var.e[0] - 1, new qi6(this, (byte) 1));
            return;
        }
        this.v0.x1(z, true);
    }

    public final void z(int i) {
        p59 p59Var = this.Q;
        if (p59Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            p59 p59Var2 = this.a;
            if (p59Var2.b0 != p59Var2.e[0] - 1) {
                p59Var2.u0 = new vi6(this, i, (byte) 0);
                return;
            }
            p59Var.u0 = new qi6(this, (byte) 3);
            s59 s59Var = this.s;
            s59Var.setAutoRepeat(false);
            p59Var.I(0, false, false);
            s59Var.setAnimation(p59Var);
            s59Var.d();
            return;
        }
        this.v0.A1(i, true);
    }
}
