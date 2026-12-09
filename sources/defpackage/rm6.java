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
public final class rm6 extends nva implements zu7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final la9 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final ia9 Q;
    public final ia9 R;
    public final ia9 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final ia9 a;
    public final Object a0;
    public String b;
    public int b0;
    public String c;
    public int c0;
    public String d;
    public double d0;
    public String e;
    public double e0;
    public final zl2 f;
    public boolean f0;
    public boolean g0;
    public final qk6 h;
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
    public final la9 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final em6 u0;
    public final nn6 v0;
    public final pm6 w;
    public final zk6 x;
    public final pm6 y;

    public rm6(defpackage.nn6 r32, android.content.Context r33, int r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm6.<init>(nn6, android.content.Context, int):void");
    }

    public static void p(ia9 ia9Var) {
        if (ia9Var != null) {
            ia9Var.M(nwb.x0(null, nwb.P9, false), "Bubble");
            int i = nwb.G6;
            ia9Var.M(nwb.x0(null, i, false), "Phone");
            ia9Var.M(nwb.x0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        pm6 pm6Var = this.y;
        if (pm6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (pm6Var.getAlpha() != f) {
                pm6Var.animate().cancel();
                pm6Var.animate().alpha(f).setDuration(150L).start();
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
        nn6 nn6Var = this.v0;
        if (nn6Var.G != 0) {
            nn6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            nn6Var.K1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
            String M0 = kh6.M0(2131751221, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.V2(kh6.a0("EditNumberInfo", null, 2131751220, this.b));
            alertDialog$Builder.j(kh6.M0(2131751999, null), null);
            alertDialog$Builder.g(kh6.M0(2131751293, null), new gm6(this, (byte) 0));
            nn6Var.showDialog(deVar);
            return false;
        } else {
            this.g0 = false;
            x(true);
            TLRPC.TL_auth_cancelCode tL_auth_cancelCode = new TLRPC.TL_auth_cancelCode();
            tL_auth_cancelCode.phone_number = this.d;
            tL_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) nn6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tL_auth_cancelCode, new wg2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = dv7.l4;
            byte b = this.i0;
            if (b == 15) {
                dv7.e().n(this, i3);
            } else if (b == 2) {
                bm.B3(false);
                dv7.e().n(this, i3);
            } else if (b == 3) {
                bm.A3(false);
                dv7.e().n(this, dv7.m4);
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
            zl2 zl2Var = this.f;
            if (zl2Var.f != null) {
                if (i == dv7.l4) {
                    zl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == dv7.m4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (bm.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            bm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        bna.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void f() {
        int i = dv7.l4;
        byte b = this.i0;
        if (b == 15) {
            dv7.e().n(this, i);
        } else if (b == 2) {
            bm.B3(false);
            dv7.e().n(this, i);
        } else if (b == 3) {
            bm.A3(false);
            dv7.e().n(this, dv7.m4);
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
            return kh6.M0(2131742318, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        int i3;
        nn6 nn6Var = this.v0;
        int i4 = nn6Var.a;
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
        zl2 zl2Var = this.f;
        if (str == null) {
            str = zl2Var.getCode();
        }
        int i5 = 0;
        if (TextUtils.isEmpty(str)) {
            nn6.E1(zl2Var, false);
            return;
        }
        int i6 = nn6Var.a;
        if (i6 < 1 || i6 > 4 || !zl2Var.e) {
            this.g0 = true;
            int i7 = dv7.l4;
            byte b = this.i0;
            if (b == 15) {
                dv7.e().n(this, i7);
            } else if (b == 2) {
                bm.B3(false);
                dv7.e().n(this, i7);
            } else if (b == 3) {
                dv7.e().n(this, dv7.m4);
            }
            this.f0 = false;
            byte b2 = nn6Var.G;
            if (b2 != 1) {
                if (b2 != 2) {
                    TLRPC.TL_auth_signIn tL_auth_signIn = new TLRPC.TL_auth_signIn();
                    tL_auth_signIn.phone_number = this.d;
                    tL_auth_signIn.phone_code = str;
                    tL_auth_signIn.phone_code_hash = this.c;
                    tL_auth_signIn.flags |= 1;
                    t();
                    zl2Var.e = true;
                    for (nm2 nm2Var : zl2Var.f) {
                        nm2Var.C(0.0f);
                    }
                    i3 = ((e) nn6Var).currentAccount;
                    z(ConnectionsManager.getInstance(i3).sendRequest(tL_auth_signIn, new fm6(this, tL_auth_signIn, (byte) 0), 10));
                    nn6Var.L1(true, true);
                    return;
                }
                TL_account.changePhone changephone = new TL_account.changePhone();
                changephone.phone_number = this.d;
                changephone.phone_code = str;
                changephone.phone_code_hash = this.c;
                t();
                zl2Var.e = true;
                nm2[] nm2VarArr = zl2Var.f;
                int length = nm2VarArr.length;
                while (i5 < length) {
                    nm2VarArr[i5].C(0.0f);
                    i5++;
                }
                i2 = ((e) nn6Var).currentAccount;
                z(ConnectionsManager.getInstance(i2).sendRequest(changephone, new z65(this, (byte) 8), 2));
                nn6Var.L1(true, true);
                return;
            }
            this.d = nn6Var.H;
            TL_account.confirmPhone confirmphone = new TL_account.confirmPhone();
            confirmphone.phone_code = str;
            confirmphone.phone_code_hash = this.c;
            t();
            zl2Var.e = true;
            nm2[] nm2VarArr2 = zl2Var.f;
            int length2 = nm2VarArr2.length;
            while (i5 < length2) {
                nm2VarArr2[i5].C(0.0f);
                i5++;
            }
            i = ((e) nn6Var).currentAccount;
            z(ConnectionsManager.getInstance(i).sendRequest(confirmphone, new zy3(this, confirmphone, (byte) 21), 2));
        }
    }

    @Override
    public final void j() {
        ia9 ia9Var = this.a;
        if (ia9Var != null) {
            ia9Var.I(0);
        }
        bm.g3(new em6(this, (byte) 0), nn6.C0);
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
            zl2 zl2Var = this.f;
            if (zl2Var.f != null) {
                zl2Var.setText(string2);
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
            bundle.putBundle(op9.k(b, "smsview_params_"), this.I);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            zl2 zl2Var = this.f;
            nm2[] nm2VarArr = zl2Var.f;
            if (i < nm2VarArr.length) {
                zl2Var.postDelayed(new jm6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                zl2Var.postDelayed(new g76(this, runnable, (byte) 26), (nm2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        nm2[] nm2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        zl2 zl2Var = this.f;
        if (zl2Var != null && (nm2VarArr = zl2Var.f) != null) {
            for (nm2 nm2Var : nm2VarArr) {
                if (a() && !bm.D1()) {
                    z = false;
                } else {
                    z = true;
                }
                nm2Var.setShowSoftInputOnFocusCompat(z);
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
        this.V.schedule(new qm6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = nwb.D6;
        pm6 pm6Var = this.w;
        lxb.X(pm6Var, i, null);
        pm6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new qm6(this, (byte) 1), 0L, 1000L);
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
            mf4.g(e, true);
        }
    }

    public final void t() {
        pm6 pm6Var = this.w;
        int i = nwb.D6;
        lxb.X(pm6Var, i, null);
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
            mf4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = nwb.G6;
        } else {
            i = nwb.D6;
        }
        int x0 = nwb.x0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(x0);
        textView.setLinkTextColor(nwb.x0(null, nwb.P9, false));
        int i2 = nwb.G6;
        this.r.setTextColor(nwb.x0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = nwb.y6;
            this.K.setTextColor(nwb.x0(null, i3, false));
            this.L.setTextColor(nwb.x0(null, i3, false));
            int x02 = nwb.x0(null, nwb.l6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            nn6.m1(this.M, x02, i4, mode);
            this.O = x02;
            int x03 = nwb.x0(null, i2, false);
            nn6.m1(this.N, x03, this.P, mode);
            this.P = x03;
            this.J.setTextColor(nwb.x0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        zl2 zl2Var = this.f;
        if (zl2Var != null) {
            zl2Var.invalidate();
        }
        pm6 pm6Var = this.w;
        Integer num = (Integer) pm6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(nwb.D6);
        }
        pm6Var.setTextColor(nwb.x0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(nwb.x0(null, nwb.q6, false));
        }
        this.F.setTextColor(nwb.x0(null, nwb.q7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            nn6 nn6Var = this.v0;
            if (!nn6Var.t0) {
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
                i = ((e) nn6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tL_auth_resendCode, new im6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w() {
        float f;
        zl2 zl2Var = this.f;
        try {
            zl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            nm2[] nm2VarArr = zl2Var.f;
            if (i >= nm2VarArr.length) {
                break;
            }
            nm2VarArr[i].setText("");
            zl2Var.f[i].B(1.0f);
            i++;
        }
        zk6 zk6Var = this.x;
        if (zk6Var.getCurrentView() != this.F) {
            zk6Var.showNext();
        }
        zl2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        bm.D3(f, zl2Var, new em6(this, (byte) 7));
        em6 em6Var = this.u0;
        removeCallbacks(em6Var);
        postDelayed(em6Var, 5000L);
        this.t0 = true;
    }

    public final void x(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            ia9 ia9Var = this.R;
            ia9Var.G(0);
            ia9Var.O(ia9Var.e[0] - 1, new em6(this, (byte) 1));
            return;
        }
        this.v0.y1(z, true);
    }

    public final void z(int i) {
        ia9 ia9Var = this.Q;
        if (ia9Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            ia9 ia9Var2 = this.a;
            if (ia9Var2.b0 != ia9Var2.e[0] - 1) {
                ia9Var2.u0 = new jm6(this, i, (byte) 0);
                return;
            }
            ia9Var.u0 = new em6(this, (byte) 3);
            la9 la9Var = this.s;
            la9Var.setAutoRepeat(false);
            ia9Var.J(0, false, false);
            la9Var.setAnimation(ia9Var);
            la9Var.d();
            return;
        }
        this.v0.B1(i, true);
    }
}
