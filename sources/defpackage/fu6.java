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
import org.telegram.messenger.SmsReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_changePhone;
import org.telegram.tlgen.TLMethod_account_confirmPhone;
import org.telegram.tlgen.TLMethod_account_confirmSimBind;
import org.telegram.tlgen.TLMethod_auth_cancelCode;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_auth_signIn;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class fu6 extends p5b implements r28 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final yi9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final vi9 T;
    public final vi9 U;
    public final vi9 V;
    public boolean W;
    public final vi9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final po2 f;
    public int f0;
    public double g0;
    public final bs6 h;
    public double h0;
    public boolean i0;
    public boolean j0;
    public String k0;
    public final byte l0;
    public int m0;
    public final TextView n;
    public int n0;
    public boolean o0;
    public String p0;
    public String q0;
    public final TextView r;
    public String r0;
    public final yi9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final du6 w;
    public boolean w0;
    public final ls6 x;
    public final rt6 x0;
    public final du6 y;
    public final bv6 y0;

    public fu6(defpackage.bv6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu6.<init>(bv6, android.content.Context, int):void");
    }

    public static void p(vi9 vi9Var) {
        if (vi9Var != null) {
            vi9Var.M(d7c.v0(null, d7c.J9, false), "Bubble");
            int i = d7c.A6;
            vi9Var.M(d7c.v0(null, i, false), "Phone");
            vi9Var.M(d7c.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        du6 du6Var = this.y;
        if (du6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (du6Var.getAlpha() != f) {
                du6Var.animate().cancel();
                du6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    @Override
    public final boolean a() {
        if (this.l0 != 3 && !this.y0.I1()) {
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
        bv6 bv6Var = this.y0;
        if (bv6Var.J != 0) {
            bv6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            bv6Var.a2(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
            String M0 = uo6.M0(2131751186, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(uo6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(uo6.M0(2131751964, null), null);
            alertDialog$Builder.g(uo6.M0(2131751258, null), new tt6(this, (byte) 0));
            bv6Var.showDialog(efVar);
            return false;
        } else {
            this.j0 = false;
            y(true);
            TLMethod_auth_cancelCode tLMethod_auth_cancelCode = new TLMethod_auth_cancelCode();
            tLMethod_auth_cancelCode.phone_number = this.d;
            tLMethod_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) bv6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_cancelCode, new jj2((byte) 0), 10);
            t();
            s();
            this.L = null;
            int i3 = v28.p4;
            byte b = this.l0;
            if (b == 15) {
                v28.e().n(this, i3);
            } else if (b == 2) {
                cn.C3(false);
                v28.e().n(this, i3);
            } else if (b == 3) {
                cn.B3(false);
                v28.e().n(this, v28.q4);
            }
            this.i0 = false;
            return true;
        }
    }

    @Override
    public final void d() {
        this.j0 = false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            po2 po2Var = this.f;
            if (po2Var.f != null) {
                if (i == v28.p4) {
                    po2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == v28.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (cn.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            cn.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        xwa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        int i = v28.p4;
        byte b = this.l0;
        if (b == 15) {
            v28.e().n(this, i);
        } else if (b == 2) {
            cn.C3(false);
            v28.e().n(this, i);
        } else if (b == 3) {
            cn.B3(false);
            v28.e().n(this, v28.q4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override
    public final void g() {
        Bundle bundle;
        this.o0 = false;
        this.j0 = false;
        if (this.n0 != 0 && (bundle = this.L) != null) {
            bundle.putInt("timeout", this.e0);
        }
    }

    @Override
    public String getHeaderName() {
        byte b = this.l0;
        if (b != 3 && b != 11) {
            return uo6.M0(2131742173, "YourCode");
        }
        return this.b;
    }

    @Override
    public final void h(String str) {
        int i;
        int i2;
        String str2;
        int i3;
        boolean z;
        int i4;
        int i5 = v28.p4;
        int i6 = this.y0.a;
        boolean z2 = this.j0;
        if (i6 == 11) {
            if (z2) {
                return;
            }
        } else if (!z2) {
            if ((i6 < 1 || i6 > 4) && i6 != 15) {
                return;
            }
        } else {
            return;
        }
        if (str == null) {
            str = this.f.getCode();
        }
        String str3 = str;
        boolean isEmpty = TextUtils.isEmpty(str3);
        bv6 bv6Var = this.y0;
        int i7 = 0;
        if (isEmpty) {
            bv6.U1(this.f, false);
            return;
        }
        int i8 = bv6Var.a;
        if (i8 < 1 || i8 > 4 || !this.f.e) {
            if (!bv6Var.I1() || str3.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b = this.l0;
                if (b == 15) {
                    v28.e().n(this, i5);
                } else if (b == 2) {
                    cn.C3(false);
                    v28.e().n(this, i5);
                } else if (b == 3) {
                    v28.e().n(this, v28.q4);
                }
                this.i0 = false;
                bv6 bv6Var2 = this.y0;
                byte b2 = bv6Var2.J;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            TLMethod_auth_signIn tLMethod_auth_signIn = new TLMethod_auth_signIn();
                            tLMethod_auth_signIn.phone_number = this.d;
                            tLMethod_auth_signIn.phone_code = str3;
                            tLMethod_auth_signIn.phone_code_hash = this.c;
                            if (this.l0 == 2 && str3.equals(SmsReceiver.e)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tLMethod_auth_signIn.auto_code_entry = z;
                            t();
                            po2 po2Var = this.f;
                            po2Var.e = true;
                            for (cp2 cp2Var : po2Var.f) {
                                cp2Var.C(0.0f);
                            }
                            i4 = ((e) this.y0).currentAccount;
                            z(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_signIn, new st6(this, tLMethod_auth_signIn, (byte) 0), 10));
                            this.y0.b2(true, true);
                            return;
                        }
                        this.d = bv6Var2.K;
                        t();
                        po2 po2Var2 = this.f;
                        po2Var2.e = true;
                        cp2[] cp2VarArr = po2Var2.f;
                        int length = cp2VarArr.length;
                        while (i7 < length) {
                            cp2VarArr[i7].C(0.0f);
                            i7++;
                        }
                        if (str3.equals(SmsReceiver.e)) {
                            str2 = "auto";
                        } else {
                            str2 = "manual";
                        }
                        int i9 = SmsReceiver.a;
                        i3 = ((e) this.y0).currentAccount;
                        Utilities.d.b(new pk7(k3b.n(i3), this.c, str3, i9, new o(this, str3, str2, (byte) 22), (byte) 27));
                        return;
                    }
                    TLMethod_account_changePhone tLMethod_account_changePhone = new TLMethod_account_changePhone();
                    tLMethod_account_changePhone.phone_number = this.d;
                    tLMethod_account_changePhone.phone_code = str3;
                    tLMethod_account_changePhone.phone_code_hash = this.c;
                    t();
                    po2 po2Var3 = this.f;
                    po2Var3.e = true;
                    cp2[] cp2VarArr2 = po2Var3.f;
                    int length2 = cp2VarArr2.length;
                    while (i7 < length2) {
                        cp2VarArr2[i7].C(0.0f);
                        i7++;
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_changePhone, new qk5(this, (byte) 6), 2));
                    this.y0.b2(true, true);
                    return;
                }
                this.d = bv6Var2.K;
                TLMethod_account_confirmPhone tLMethod_account_confirmPhone = new TLMethod_account_confirmPhone();
                tLMethod_account_confirmPhone.phone_code = str3;
                tLMethod_account_confirmPhone.phone_code_hash = this.c;
                t();
                po2 po2Var4 = this.f;
                po2Var4.e = true;
                cp2[] cp2VarArr3 = po2Var4.f;
                int length3 = cp2VarArr3.length;
                while (i7 < length3) {
                    cp2VarArr3[i7].C(0.0f);
                    i7++;
                }
                i = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmPhone, new o34(this, tLMethod_account_confirmPhone, (byte) 22), 2));
            }
        }
    }

    @Override
    public final void j() {
        vi9 vi9Var = this.a;
        if (vi9Var != null) {
            vi9Var.I(0);
        }
        cn.h3(new rt6(this, (byte) 0), bv6.G0);
    }

    @Override
    public final void k(Bundle bundle) {
        StringBuilder sb = new StringBuilder("smsview_params_");
        byte b = this.l0;
        sb.append((int) b);
        Bundle bundle2 = bundle.getBundle(sb.toString());
        this.L = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("catchedPhone");
        if (string != null) {
            this.r0 = string;
        }
        String string2 = bundle.getString("smsview_code_" + ((int) b));
        if (string2 != null) {
            po2 po2Var = this.f;
            if (po2Var.f != null) {
                po2Var.setText(string2);
            }
        }
        int i = bundle.getInt("time");
        if (i != 0) {
            this.e0 = i;
        }
        int i2 = bundle.getInt("open");
        if (i2 != 0) {
            this.c0 = i2;
        }
    }

    @Override
    public final void l(Bundle bundle) {
        String code = this.f.getCode();
        int length = code.length();
        byte b = this.l0;
        if (length != 0) {
            bundle.putString("smsview_code_" + ((int) b), code);
        }
        String str = this.r0;
        if (str != null) {
            bundle.putString("catchedPhone", str);
        }
        if (this.L != null) {
            bundle.putBundle(bxb.i(b, "smsview_params_"), this.L);
        }
        int i = this.e0;
        if (i != 0) {
            bundle.putInt("time", i);
        }
        int i2 = this.c0;
        if (i2 != 0) {
            bundle.putInt("open", i2);
        }
    }

    @Override
    public final void m(android.os.Bundle r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            po2 po2Var = this.f;
            cp2[] cp2VarArr = po2Var.f;
            if (i < cp2VarArr.length) {
                po2Var.postDelayed(new yt6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                po2Var.postDelayed(new ht6(this, runnable, (byte) 5), (cp2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        cp2[] cp2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        po2 po2Var = this.f;
        if (po2Var != null && (cp2VarArr = po2Var.f) != null) {
            for (cp2 cp2Var : cp2VarArr) {
                if (a() && !cn.E1()) {
                    z = false;
                } else {
                    z = true;
                }
                cp2Var.setShowSoftInputOnFocusCompat(z);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.x0);
    }

    public final void q() {
        if (this.b0 != null) {
            return;
        }
        this.f0 = 15000;
        int i = this.e0;
        if (i > 15000) {
            this.f0 = i;
        }
        this.b0 = new Timer();
        this.h0 = System.currentTimeMillis();
        this.b0.schedule(new eu6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = d7c.x6;
        du6 du6Var = this.w;
        f8c.X(du6Var, i, null);
        du6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new eu6(this, (byte) 1), 0L, 1000L);
    }

    public final void s() {
        try {
            synchronized (this.d0) {
                Timer timer = this.b0;
                if (timer != null) {
                    timer.cancel();
                    this.b0 = null;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void t() {
        du6 du6Var = this.w;
        int i = d7c.x6;
        f8c.X(du6Var, i, null);
        this.w.setTag(2131296388, Integer.valueOf(i));
        try {
            synchronized (this.d0) {
                Timer timer = this.a0;
                if (timer != null) {
                    timer.cancel();
                    this.a0 = null;
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.y0.J == 1) {
            i = d7c.A6;
        } else {
            i = d7c.x6;
        }
        int v0 = d7c.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(d7c.v0(null, d7c.J9, false));
        int i2 = d7c.A6;
        this.r.setTextColor(d7c.v0(null, i2, false));
        byte b = this.l0;
        if (b == 11) {
            int i3 = d7c.s6;
            this.N.setTextColor(d7c.v0(null, i3, false));
            this.O.setTextColor(d7c.v0(null, i3, false));
            int v02 = d7c.v0(null, d7c.f6, false);
            int i4 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            bv6.B1(this.P, v02, i4, mode);
            this.R = v02;
            int v03 = d7c.v0(null, i2, false);
            bv6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(d7c.v0(null, i2, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        po2 po2Var = this.f;
        if (po2Var != null) {
            po2Var.invalidate();
        }
        du6 du6Var = this.w;
        Integer num = (Integer) du6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(d7c.x6);
        }
        du6Var.setTextColor(d7c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(d7c.v0(null, d7c.k6, false));
        }
        this.I.setTextColor(d7c.v0(null, d7c.k7, false));
    }

    public final void v() {
        int i;
        if (!this.j0 && !this.o0) {
            bv6 bv6Var = this.y0;
            if (!bv6Var.x0) {
                this.o0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.l0);
                this.j0 = true;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                tLMethod_auth_resendCode.phone_number = this.d;
                tLMethod_auth_resendCode.phone_code_hash = this.c;
                i = ((e) bv6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new xt6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w(String str, TL_account.inputSimInfo inputsiminfo, TL_account.inputSimStatus inputsimstatus, String str2, boolean z) {
        int i;
        TLMethod_account_confirmSimBind tLMethod_account_confirmSimBind = new TLMethod_account_confirmSimBind();
        tLMethod_account_confirmSimBind.phone_code = str;
        tLMethod_account_confirmSimBind.phone_code_hash = this.c;
        tLMethod_account_confirmSimBind.sim = inputsiminfo;
        tLMethod_account_confirmSimBind.status = inputsimstatus;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmSimBind, new ut6(this, inputsimstatus, inputsiminfo, str2, z, str, tLMethod_account_confirmSimBind), 2));
    }

    public final void x() {
        float f;
        po2 po2Var = this.f;
        try {
            po2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            cp2[] cp2VarArr = po2Var.f;
            if (i >= cp2VarArr.length) {
                break;
            }
            cp2VarArr[i].setText("");
            po2Var.f[i].B(1.0f);
            i++;
        }
        ls6 ls6Var = this.x;
        if (ls6Var.getCurrentView() != this.I) {
            ls6Var.showNext();
        }
        po2Var.f[0].requestFocus();
        if (this.l0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        cn.E3(f, po2Var, new rt6(this, (byte) 7));
        rt6 rt6Var = this.x0;
        removeCallbacks(rt6Var);
        postDelayed(rt6Var, 5000L);
        this.w0 = true;
    }

    public final void y(boolean z) {
        if (this.T != null) {
            if (!this.W) {
                return;
            }
            this.W = false;
            this.s.setAutoRepeat(false);
            vi9 vi9Var = this.U;
            vi9Var.G(0);
            vi9Var.O(vi9Var.e[0] - 1, new rt6(this, (byte) 1));
            return;
        }
        this.y0.O1(z, true);
    }

    public final void z(int i) {
        vi9 vi9Var = this.T;
        if (vi9Var != null) {
            if (this.W) {
                return;
            }
            this.W = true;
            vi9 vi9Var2 = this.a;
            if (vi9Var2.e0 != vi9Var2.e[0] - 1) {
                vi9Var2.v0 = new yt6(this, i, (byte) 0);
                return;
            }
            vi9Var.v0 = new rt6(this, (byte) 3);
            yi9 yi9Var = this.s;
            yi9Var.setAutoRepeat(false);
            vi9Var.J(0, false, false);
            yi9Var.setAnimation(vi9Var);
            yi9Var.d();
            return;
        }
        this.y0.R1(i, true);
    }
}
