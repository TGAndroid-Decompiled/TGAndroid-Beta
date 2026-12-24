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
public final class iu6 extends o6b implements f38 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final yj9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final vj9 T;
    public final vj9 U;
    public final vj9 V;
    public boolean W;
    public final vj9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final ro2 f;
    public int f0;
    public double g0;
    public final es6 h;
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
    public final yj9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final gu6 w;
    public boolean w0;
    public final ns6 x;
    public final ut6 x0;
    public final gu6 y;
    public final ev6 y0;

    public iu6(defpackage.ev6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu6.<init>(ev6, android.content.Context, int):void");
    }

    public static void p(vj9 vj9Var) {
        if (vj9Var != null) {
            vj9Var.M(l8c.v0(null, l8c.J9, false), "Bubble");
            int i = l8c.A6;
            vj9Var.M(l8c.v0(null, i, false), "Phone");
            vj9Var.M(l8c.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        gu6 gu6Var = this.y;
        if (gu6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (gu6Var.getAlpha() != f) {
                gu6Var.animate().cancel();
                gu6Var.animate().alpha(f).setDuration(150L).start();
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
        ev6 ev6Var = this.y0;
        if (ev6Var.J != 0) {
            ev6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            ev6Var.a2(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
            String M0 = xo6.M0(2131751186, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.W2(xo6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(xo6.M0(2131751964, null), null);
            alertDialog$Builder.g(xo6.M0(2131751258, null), new wt6(this, (byte) 0));
            ev6Var.showDialog(efVar);
            return false;
        } else {
            this.j0 = false;
            y(true);
            TLMethod_auth_cancelCode tLMethod_auth_cancelCode = new TLMethod_auth_cancelCode();
            tLMethod_auth_cancelCode.phone_number = this.d;
            tLMethod_auth_cancelCode.phone_code_hash = this.c;
            i = ((e) ev6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_cancelCode, new lj2((byte) 0), 10);
            t();
            s();
            this.L = null;
            int i3 = j38.p4;
            byte b = this.l0;
            if (b == 15) {
                j38.e().n(this, i3);
            } else if (b == 2) {
                cn.C3(false);
                j38.e().n(this, i3);
            } else if (b == 3) {
                cn.B3(false);
                j38.e().n(this, j38.q4);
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
            ro2 ro2Var = this.f;
            if (ro2Var.f != null) {
                if (i == j38.p4) {
                    ro2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == j38.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (cn.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            cn.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        yxa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        int i = j38.p4;
        byte b = this.l0;
        if (b == 15) {
            j38.e().n(this, i);
        } else if (b == 2) {
            cn.C3(false);
            j38.e().n(this, i);
        } else if (b == 3) {
            cn.B3(false);
            j38.e().n(this, j38.q4);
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
            return xo6.M0(2131742170, "YourCode");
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
        int i5 = j38.p4;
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
        ev6 ev6Var = this.y0;
        int i7 = 0;
        if (isEmpty) {
            ev6.U1(this.f, false);
            return;
        }
        int i8 = ev6Var.a;
        if (i8 < 1 || i8 > 4 || !this.f.e) {
            if (!ev6Var.I1() || str3.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b = this.l0;
                if (b == 15) {
                    j38.e().n(this, i5);
                } else if (b == 2) {
                    cn.C3(false);
                    j38.e().n(this, i5);
                } else if (b == 3) {
                    j38.e().n(this, j38.q4);
                }
                this.i0 = false;
                ev6 ev6Var2 = this.y0;
                byte b2 = ev6Var2.J;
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
                            ro2 ro2Var = this.f;
                            ro2Var.e = true;
                            for (ep2 ep2Var : ro2Var.f) {
                                ep2Var.C(0.0f);
                            }
                            i4 = ((e) this.y0).currentAccount;
                            z(ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_signIn, new vt6(this, tLMethod_auth_signIn, (byte) 0), 10));
                            this.y0.b2(true, true);
                            return;
                        }
                        this.d = ev6Var2.K;
                        t();
                        ro2 ro2Var2 = this.f;
                        ro2Var2.e = true;
                        ep2[] ep2VarArr = ro2Var2.f;
                        int length = ep2VarArr.length;
                        while (i7 < length) {
                            ep2VarArr[i7].C(0.0f);
                            i7++;
                        }
                        if (str3.equals(SmsReceiver.e)) {
                            str2 = "auto";
                        } else {
                            str2 = "manual";
                        }
                        int i9 = SmsReceiver.a;
                        i3 = ((e) this.y0).currentAccount;
                        Utilities.d.b(new fl7(k4b.n(i3), this.c, str3, i9, new o(this, str3, str2, (byte) 22), (byte) 27));
                        return;
                    }
                    TLMethod_account_changePhone tLMethod_account_changePhone = new TLMethod_account_changePhone();
                    tLMethod_account_changePhone.phone_number = this.d;
                    tLMethod_account_changePhone.phone_code = str3;
                    tLMethod_account_changePhone.phone_code_hash = this.c;
                    t();
                    ro2 ro2Var3 = this.f;
                    ro2Var3.e = true;
                    ep2[] ep2VarArr2 = ro2Var3.f;
                    int length2 = ep2VarArr2.length;
                    while (i7 < length2) {
                        ep2VarArr2[i7].C(0.0f);
                        i7++;
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_changePhone, new uk5(this, (byte) 6), 2));
                    this.y0.b2(true, true);
                    return;
                }
                this.d = ev6Var2.K;
                TLMethod_account_confirmPhone tLMethod_account_confirmPhone = new TLMethod_account_confirmPhone();
                tLMethod_account_confirmPhone.phone_code = str3;
                tLMethod_account_confirmPhone.phone_code_hash = this.c;
                t();
                ro2 ro2Var4 = this.f;
                ro2Var4.e = true;
                ep2[] ep2VarArr3 = ro2Var4.f;
                int length3 = ep2VarArr3.length;
                while (i7 < length3) {
                    ep2VarArr3[i7].C(0.0f);
                    i7++;
                }
                i = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmPhone, new q34(this, tLMethod_account_confirmPhone, (byte) 22), 2));
            }
        }
    }

    @Override
    public final void j() {
        vj9 vj9Var = this.a;
        if (vj9Var != null) {
            vj9Var.I(0);
        }
        cn.h3(new ut6(this, (byte) 0), ev6.G0);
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
            ro2 ro2Var = this.f;
            if (ro2Var.f != null) {
                ro2Var.setText(string2);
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
            bundle.putBundle(dg9.m(b, "smsview_params_"), this.L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            ro2 ro2Var = this.f;
            ep2[] ep2VarArr = ro2Var.f;
            if (i < ep2VarArr.length) {
                ro2Var.postDelayed(new bu6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                ro2Var.postDelayed(new kt6(this, runnable, (byte) 5), (ep2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        ep2[] ep2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        ro2 ro2Var = this.f;
        if (ro2Var != null && (ep2VarArr = ro2Var.f) != null) {
            for (ep2 ep2Var : ep2VarArr) {
                if (a() && !cn.E1()) {
                    z = false;
                } else {
                    z = true;
                }
                ep2Var.setShowSoftInputOnFocusCompat(z);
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
        this.b0.schedule(new hu6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = l8c.x6;
        gu6 gu6Var = this.w;
        n9c.X(gu6Var, i, null);
        gu6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new hu6(this, (byte) 1), 0L, 1000L);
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
            tk4.g(e, true);
        }
    }

    public final void t() {
        gu6 gu6Var = this.w;
        int i = l8c.x6;
        n9c.X(gu6Var, i, null);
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
            tk4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.y0.J == 1) {
            i = l8c.A6;
        } else {
            i = l8c.x6;
        }
        int v0 = l8c.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(l8c.v0(null, l8c.J9, false));
        int i2 = l8c.A6;
        this.r.setTextColor(l8c.v0(null, i2, false));
        byte b = this.l0;
        if (b == 11) {
            int i3 = l8c.s6;
            this.N.setTextColor(l8c.v0(null, i3, false));
            this.O.setTextColor(l8c.v0(null, i3, false));
            int v02 = l8c.v0(null, l8c.f6, false);
            int i4 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ev6.B1(this.P, v02, i4, mode);
            this.R = v02;
            int v03 = l8c.v0(null, i2, false);
            ev6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(l8c.v0(null, i2, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        ro2 ro2Var = this.f;
        if (ro2Var != null) {
            ro2Var.invalidate();
        }
        gu6 gu6Var = this.w;
        Integer num = (Integer) gu6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(l8c.x6);
        }
        gu6Var.setTextColor(l8c.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(l8c.v0(null, l8c.k6, false));
        }
        this.I.setTextColor(l8c.v0(null, l8c.k7, false));
    }

    public final void v() {
        int i;
        if (!this.j0 && !this.o0) {
            ev6 ev6Var = this.y0;
            if (!ev6Var.x0) {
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
                i = ((e) ev6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_auth_resendCode, new au6(this, bundle, (byte) 1), 10));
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
        z(ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_confirmSimBind, new xt6(this, inputsimstatus, inputsiminfo, str2, z, str, tLMethod_account_confirmSimBind), 2));
    }

    public final void x() {
        float f;
        ro2 ro2Var = this.f;
        try {
            ro2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            ep2[] ep2VarArr = ro2Var.f;
            if (i >= ep2VarArr.length) {
                break;
            }
            ep2VarArr[i].setText("");
            ro2Var.f[i].B(1.0f);
            i++;
        }
        ns6 ns6Var = this.x;
        if (ns6Var.getCurrentView() != this.I) {
            ns6Var.showNext();
        }
        ro2Var.f[0].requestFocus();
        if (this.l0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        cn.E3(f, ro2Var, new ut6(this, (byte) 7));
        ut6 ut6Var = this.x0;
        removeCallbacks(ut6Var);
        postDelayed(ut6Var, 5000L);
        this.w0 = true;
    }

    public final void y(boolean z) {
        if (this.T != null) {
            if (!this.W) {
                return;
            }
            this.W = false;
            this.s.setAutoRepeat(false);
            vj9 vj9Var = this.U;
            vj9Var.G(0);
            vj9Var.O(vj9Var.e[0] - 1, new ut6(this, (byte) 1));
            return;
        }
        this.y0.O1(z, true);
    }

    public final void z(int i) {
        vj9 vj9Var = this.T;
        if (vj9Var != null) {
            if (this.W) {
                return;
            }
            this.W = true;
            vj9 vj9Var2 = this.a;
            if (vj9Var2.e0 != vj9Var2.e[0] - 1) {
                vj9Var2.v0 = new bu6(this, i, (byte) 0);
                return;
            }
            vj9Var.v0 = new ut6(this, (byte) 3);
            yj9 yj9Var = this.s;
            yj9Var.setAutoRepeat(false);
            vj9Var.J(0, false, false);
            yj9Var.setAnimation(vj9Var);
            yj9Var.d();
            return;
        }
        this.y0.R1(i, true);
    }
}
