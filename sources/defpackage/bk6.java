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
public final class bk6 extends bsa implements jr7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final u69 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final r69 Q;
    public final r69 R;
    public final r69 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final r69 a;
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
    public final bi6 h;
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
    public final u69 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final oj6 u0;
    public final yk6 v0;
    public final zj6 w;
    public final ki6 x;
    public final zj6 y;

    public bk6(defpackage.yk6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk6.<init>(yk6, android.content.Context, int):void");
    }

    public static void p(r69 r69Var) {
        if (r69Var != null) {
            r69Var.L(ctb.w0(null, ctb.P9, false), "Bubble");
            int i = ctb.G6;
            r69Var.L(ctb.w0(null, i, false), "Phone");
            r69Var.L(ctb.w0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        zj6 zj6Var = this.y;
        if (zj6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (zj6Var.getAlpha() != f) {
                zj6Var.animate().cancel();
                zj6Var.animate().alpha(f).setDuration(150L).start();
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
        yk6 yk6Var = this.v0;
        if (yk6Var.G != 0) {
            yk6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            yk6Var.I1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
            String M0 = ve6.M0(2131751220, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = gl.T2(ve6.a0("EditNumberInfo", null, 2131751219, this.b));
            alertDialog$Builder.j(ve6.M0(2131751998, null), null);
            alertDialog$Builder.g(ve6.M0(2131751292, null), new qj6(this, (byte) 0));
            yk6Var.showDialog(hdVar);
            return false;
        } else {
            this.g0 = false;
            y(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) yk6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new ag2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = nr7.j4;
            byte b = this.i0;
            if (b == 15) {
                nr7.e().n(this, i3);
            } else if (b == 2) {
                gl.z3(false);
                nr7.e().n(this, i3);
            } else if (b == 3) {
                gl.y3(false);
                nr7.e().n(this, nr7.k4);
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
                if (i == nr7.j4) {
                    dl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == nr7.k4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (gl.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            gl.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        vja.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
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
        int i = nr7.j4;
        byte b = this.i0;
        if (b == 15) {
            nr7.e().n(this, i);
        } else if (b == 2) {
            gl.z3(false);
            nr7.e().n(this, i);
        } else if (b == 3) {
            gl.y3(false);
            nr7.e().n(this, nr7.k4);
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
            return ve6.M0(2131742377, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        yk6 yk6Var = this.v0;
        int i4 = yk6Var.a;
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
            yk6.D1(dl2Var, false);
            return;
        }
        int i6 = yk6Var.a;
        if (i6 < 1 || i6 > 4 || !dl2Var.e) {
            this.g0 = true;
            int i7 = nr7.j4;
            byte b = this.i0;
            if (b == 15) {
                nr7.e().n(this, i7);
            } else if (b == 2) {
                gl.z3(false);
                nr7.e().n(this, i7);
            } else if (b == 3) {
                nr7.e().n(this, nr7.k4);
            }
            this.f0 = false;
            byte b2 = yk6Var.G;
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
                    i3 = ((e) yk6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new pj6(this, tL_auth_signIn, (byte) 0), 10));
                    yk6Var.J1(true, true);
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
                i2 = ((e) yk6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new m45(this, (byte) 8), 2));
                yk6Var.J1(true, true);
                return;
            }
            this.d = yk6Var.H;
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
            i = ((e) yk6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new wx3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        r69 r69Var = this.a;
        if (r69Var != null) {
            r69Var.H(0);
        }
        gl.e3(new oj6(this, (byte) 0), yk6.A0);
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
            bundle.putBundle(mm9.j(b, "smsview_params_"), this.I);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk6.m(android.os.Bundle, boolean):void");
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
                dl2Var.postDelayed(new tj6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                dl2Var.postDelayed(new d96(this, runnable, (byte) 21), (rl2VarArr.length * 75) + 400);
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
        this.V.schedule(new ak6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = ctb.D6;
        zj6 zj6Var = this.w;
        aub.X(zj6Var, i, null);
        zj6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new ak6(this, (byte) 1), 0L, 1000L);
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
            ae4.g(e, true);
        }
    }

    public final void t() {
        zj6 zj6Var = this.w;
        int i = ctb.D6;
        aub.X(zj6Var, i, null);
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
            ae4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bk6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = ctb.G6;
        } else {
            i = ctb.D6;
        }
        int w0 = ctb.w0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(w0);
        textView.setLinkTextColor(ctb.w0(null, ctb.P9, false));
        int i2 = ctb.G6;
        this.r.setTextColor(ctb.w0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = ctb.y6;
            this.K.setTextColor(ctb.w0(null, i3, false));
            this.L.setTextColor(ctb.w0(null, i3, false));
            int w02 = ctb.w0(null, ctb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            yk6.l1(this.M, w02, i4, mode);
            this.O = w02;
            int w03 = ctb.w0(null, i2, false);
            yk6.l1(this.N, w03, this.P, mode);
            this.P = w03;
            this.J.setTextColor(ctb.w0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        dl2 dl2Var = this.f;
        if (dl2Var != null) {
            dl2Var.invalidate();
        }
        zj6 zj6Var = this.w;
        Integer num = (Integer) zj6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(ctb.D6);
        }
        zj6Var.setTextColor(ctb.w0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(ctb.w0(null, ctb.q6, false));
        }
        this.F.setTextColor(ctb.w0(null, ctb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            yk6 yk6Var = this.v0;
            if (!yk6Var.r0) {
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
                i = ((e) yk6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new sj6(this, bundle, (byte) 1), 10));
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
        ki6 ki6Var = this.x;
        if (ki6Var.getCurrentView() != this.F) {
            ki6Var.showNext();
        }
        dl2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        gl.B3(f, dl2Var, new oj6(this, (byte) 7));
        oj6 oj6Var = this.u0;
        removeCallbacks(oj6Var);
        postDelayed(oj6Var, 5000L);
        this.t0 = true;
    }

    public final void y(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            r69 r69Var = this.R;
            r69Var.F(0);
            r69Var.N(r69Var.e[0] - 1, new oj6(this, (byte) 1));
            return;
        }
        this.v0.x1(z, true);
    }

    public final void z(int i) {
        r69 r69Var = this.Q;
        if (r69Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            r69 r69Var2 = this.a;
            if (r69Var2.b0 != r69Var2.e[0] - 1) {
                r69Var2.u0 = new tj6(this, i, (byte) 0);
                return;
            }
            r69Var.u0 = new oj6(this, (byte) 3);
            u69 u69Var = this.s;
            u69Var.setAutoRepeat(false);
            r69Var.I(0, false, false);
            u69Var.setAnimation(r69Var);
            u69Var.d();
            return;
        }
        this.v0.A1(i, true);
    }
}
