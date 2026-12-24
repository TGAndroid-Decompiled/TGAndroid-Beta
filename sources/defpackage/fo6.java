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
public final class fo6 extends uya implements tw7 {
    public final FrameLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final fd9 H;
    public Bundle I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final ImageView M;
    public final ImageView N;
    public int O;
    public int P;
    public final cd9 Q;
    public final cd9 R;
    public final cd9 S;
    public boolean T;
    public Timer U;
    public Timer V;
    public int W;
    public final cd9 a;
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
    public final dm6 h;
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
    public final fd9 s;
    public TLRPC.TL_auth_sentCode s0;
    public boolean t0;
    public final rn6 u0;
    public final cp6 v0;
    public final do6 w;
    public final mm6 x;
    public final do6 y;

    public fo6(defpackage.cp6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo6.<init>(cp6, android.content.Context, int):void");
    }

    public static void p(cd9 cd9Var) {
        if (cd9Var != null) {
            cd9Var.M(p0c.v0(null, p0c.J9, false), "Bubble");
            int i = p0c.A6;
            cd9Var.M(p0c.v0(null, i, false), "Phone");
            cd9Var.M(p0c.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        do6 do6Var = this.y;
        if (do6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (do6Var.getAlpha() != f) {
                do6Var.animate().cancel();
                do6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    public final void A(int i) {
        cd9 cd9Var = this.Q;
        if (cd9Var != null) {
            if (this.T) {
                return;
            }
            this.T = true;
            cd9 cd9Var2 = this.a;
            if (cd9Var2.b0 != cd9Var2.e[0] - 1) {
                cd9Var2.s0 = new yn6(this, i, (byte) 0);
                return;
            }
            cd9Var.s0 = new rn6(this, (byte) 3);
            fd9 fd9Var = this.s;
            fd9Var.setAutoRepeat(false);
            cd9Var.J(0, false, false);
            fd9Var.setAnimation(cd9Var);
            fd9Var.d();
            return;
        }
        this.v0.K1(i, true);
    }

    @Override
    public final boolean a() {
        if (this.i0 != 3 && !this.v0.B1()) {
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
        cp6 cp6Var = this.v0;
        if (cp6Var.G != 0) {
            cp6Var.finishFragment();
            return false;
        }
        int i2 = this.k0;
        if (i2 != 0) {
            cp6Var.T1(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
            String M0 = wi6.M0(2131751219, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = bm.W2(wi6.a0("EditNumberInfo", null, 2131751218, this.b));
            alertDialog$Builder.j(wi6.M0(2131751997, null), null);
            alertDialog$Builder.g(wi6.M0(2131751291, null), new tn6(this, (byte) 0));
            cp6Var.showDialog(deVar);
            return false;
        } else {
            this.g0 = false;
            z(true);
            TLMethod_auth_cancelCode tLMethod_auth_cancelCode = new TLMethod_auth_cancelCode();
            tLMethod_auth_cancelCode.phone_number = this.d;
            tLMethod_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) cp6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_cancelCode, new eh2((byte) 0), 10);
            t();
            s();
            this.I = null;
            int i3 = xw7.o4;
            byte b = this.i0;
            if (b == 15) {
                xw7.e().n(this, i3);
            } else if (b == 2) {
                bm.C3(false);
                xw7.e().n(this, i3);
            } else if (b == 3) {
                bm.B3(false);
                xw7.e().n(this, xw7.p4);
            }
            this.f0 = false;
            return true;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.f0) {
            lm2 lm2Var = this.f;
            if (lm2Var.f != null) {
                if (i == xw7.o4) {
                    lm2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == xw7.p4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (bm.x(this.m0, valueOf)) {
                        if (!this.m0.equals("*")) {
                            this.o0 = valueOf;
                            bm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        hqa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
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
        int i = xw7.o4;
        byte b = this.i0;
        if (b == 15) {
            xw7.e().n(this, i);
        } else if (b == 2) {
            bm.C3(false);
            xw7.e().n(this, i);
        } else if (b == 3) {
            bm.B3(false);
            xw7.e().n(this, xw7.p4);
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
            return wi6.M0(2131742201, "YourCode");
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
        int i5 = xw7.o4;
        int i6 = this.v0.a;
        boolean z2 = this.g0;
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
        cp6 cp6Var = this.v0;
        int i7 = 0;
        if (isEmpty) {
            cp6.N1(this.f, false);
            return;
        }
        int i8 = cp6Var.a;
        if (i8 < 1 || i8 > 4 || !this.f.e) {
            if (!cp6Var.B1() || str3.equals(SmsReceiver.e)) {
                this.g0 = true;
                byte b = this.i0;
                if (b == 15) {
                    xw7.e().n(this, i5);
                } else if (b == 2) {
                    bm.C3(false);
                    xw7.e().n(this, i5);
                } else if (b == 3) {
                    xw7.e().n(this, xw7.p4);
                }
                this.f0 = false;
                cp6 cp6Var2 = this.v0;
                byte b2 = cp6Var2.G;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            TLMethod_auth_signIn tLMethod_auth_signIn = new TLMethod_auth_signIn();
                            tLMethod_auth_signIn.phone_number = this.d;
                            tLMethod_auth_signIn.phone_code = str3;
                            tLMethod_auth_signIn.phone_code_hash = this.c;
                            if (this.i0 == 2 && str3.equals(SmsReceiver.e)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tLMethod_auth_signIn.auto_code_entry = z;
                            t();
                            lm2 lm2Var = this.f;
                            lm2Var.e = true;
                            for (ym2 ym2Var : lm2Var.f) {
                                ym2Var.C(0.0f);
                            }
                            i4 = ((e) this.v0).currentAccount;
                            A(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_signIn, new sn6(this, tLMethod_auth_signIn, (byte) 0), 10));
                            this.v0.U1(true, true);
                            return;
                        }
                        this.d = cp6Var2.H;
                        t();
                        lm2 lm2Var2 = this.f;
                        lm2Var2.e = true;
                        ym2[] ym2VarArr = lm2Var2.f;
                        int length = ym2VarArr.length;
                        while (i7 < length) {
                            ym2VarArr[i7].C(0.0f);
                            i7++;
                        }
                        if (str3.equals(SmsReceiver.e)) {
                            str2 = "auto";
                        } else {
                            str2 = "manual";
                        }
                        int i9 = SmsReceiver.a;
                        i3 = ((e) this.v0).currentAccount;
                        Utilities.d.b(new ef7(swa.n(i3), this.c, str3, i9, new p(this, str3, str2, (byte) 22), (byte) 27));
                        return;
                    }
                    TLMethod_account_changePhone tLMethod_account_changePhone = new TLMethod_account_changePhone();
                    tLMethod_account_changePhone.phone_number = this.d;
                    tLMethod_account_changePhone.phone_code = str3;
                    tLMethod_account_changePhone.phone_code_hash = this.c;
                    t();
                    lm2 lm2Var3 = this.f;
                    lm2Var3.e = true;
                    ym2[] ym2VarArr2 = lm2Var3.f;
                    int length2 = ym2VarArr2.length;
                    while (i7 < length2) {
                        ym2VarArr2[i7].C(0.0f);
                        i7++;
                    }
                    i2 = ((e) this.v0).currentAccount;
                    A(ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_changePhone, new ef5(this, (byte) 6), 2));
                    this.v0.U1(true, true);
                    return;
                }
                this.d = cp6Var2.H;
                TLMethod_account_confirmPhone tLMethod_account_confirmPhone = new TLMethod_account_confirmPhone();
                tLMethod_account_confirmPhone.phone_code = str3;
                tLMethod_account_confirmPhone.phone_code_hash = this.c;
                t();
                lm2 lm2Var4 = this.f;
                lm2Var4.e = true;
                ym2[] ym2VarArr3 = lm2Var4.f;
                int length3 = ym2VarArr3.length;
                while (i7 < length3) {
                    ym2VarArr3[i7].C(0.0f);
                    i7++;
                }
                i = ((e) this.v0).currentAccount;
                A(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmPhone, new oz3(this, tLMethod_account_confirmPhone, (byte) 22), 2));
            }
        }
    }

    @Override
    public final void j() {
        cd9 cd9Var = this.a;
        if (cd9Var != null) {
            cd9Var.I(0);
        }
        bm.h3(new rn6(this, (byte) 0), cp6.D0);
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
            bundle.putBundle(nu9.k(b, "smsview_params_"), this.I);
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
    public final void m(android.os.Bundle r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.i0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            lm2 lm2Var = this.f;
            ym2[] ym2VarArr = lm2Var.f;
            if (i < ym2VarArr.length) {
                lm2Var.postDelayed(new yn6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                lm2Var.postDelayed(new n86(this, runnable, (byte) 27), (ym2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ym2[] ym2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        lm2 lm2Var = this.f;
        if (lm2Var != null && (ym2VarArr = lm2Var.f) != null) {
            for (ym2 ym2Var : ym2VarArr) {
                if (a() && !bm.E1()) {
                    z = false;
                } else {
                    z = true;
                }
                ym2Var.setShowSoftInputOnFocusCompat(z);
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
        this.V.schedule(new eo6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.U != null) {
            return;
        }
        int i = p0c.x6;
        do6 do6Var = this.w;
        r1c.X(do6Var, i, null);
        do6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.U = timer;
        timer.schedule(new eo6(this, (byte) 1), 0L, 1000L);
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
            zf4.g(e, true);
        }
    }

    public final void t() {
        do6 do6Var = this.w;
        int i = p0c.x6;
        r1c.X(do6Var, i, null);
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
            zf4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.v0.G == 1) {
            i = p0c.A6;
        } else {
            i = p0c.x6;
        }
        int v0 = p0c.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(p0c.v0(null, p0c.J9, false));
        int i2 = p0c.A6;
        this.r.setTextColor(p0c.v0(null, i2, false));
        byte b = this.i0;
        if (b == 11) {
            int i3 = p0c.s6;
            this.K.setTextColor(p0c.v0(null, i3, false));
            this.L.setTextColor(p0c.v0(null, i3, false));
            int v02 = p0c.v0(null, p0c.f6, false);
            int i4 = this.O;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cp6.u1(this.M, v02, i4, mode);
            this.O = v02;
            int v03 = p0c.v0(null, i2, false);
            cp6.u1(this.N, v03, this.P, mode);
            this.P = v03;
            this.J.setTextColor(p0c.v0(null, i2, false));
        }
        p(this.a);
        p(this.Q);
        p(this.R);
        p(this.S);
        lm2 lm2Var = this.f;
        if (lm2Var != null) {
            lm2Var.invalidate();
        }
        do6 do6Var = this.w;
        Integer num = (Integer) do6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(p0c.x6);
        }
        do6Var.setTextColor(p0c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(p0c.v0(null, p0c.k6, false));
        }
        this.F.setTextColor(p0c.v0(null, p0c.k7, false));
    }

    public final void v() {
        int i;
        if (!this.g0 && !this.l0) {
            cp6 cp6Var = this.v0;
            if (!cp6Var.u0) {
                this.l0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.i0);
                this.g0 = true;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
                tLMethod_auth_resendCode.phone_number = this.d;
                tLMethod_auth_resendCode.phone_code_hash = this.c;
                i = ((e) cp6Var).currentAccount;
                A(ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new xn6(this, bundle, (byte) 1), 10));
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
        i = ((e) this.v0).currentAccount;
        A(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmSimBind, new un6(this, inputsimstatus, inputsiminfo, str2, z, str, tLMethod_account_confirmSimBind), 2));
    }

    public final void y() {
        float f;
        lm2 lm2Var = this.f;
        try {
            lm2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            ym2[] ym2VarArr = lm2Var.f;
            if (i >= ym2VarArr.length) {
                break;
            }
            ym2VarArr[i].setText("");
            lm2Var.f[i].B(1.0f);
            i++;
        }
        mm6 mm6Var = this.x;
        if (mm6Var.getCurrentView() != this.F) {
            mm6Var.showNext();
        }
        lm2Var.f[0].requestFocus();
        if (this.i0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        bm.E3(f, lm2Var, new rn6(this, (byte) 7));
        rn6 rn6Var = this.u0;
        removeCallbacks(rn6Var);
        postDelayed(rn6Var, 5000L);
        this.t0 = true;
    }

    public final void z(boolean z) {
        if (this.Q != null) {
            if (!this.T) {
                return;
            }
            this.T = false;
            this.s.setAutoRepeat(false);
            cd9 cd9Var = this.R;
            cd9Var.G(0);
            cd9Var.O(cd9Var.e[0] - 1, new rn6(this, (byte) 1));
            return;
        }
        this.v0.H1(z, true);
    }
}
