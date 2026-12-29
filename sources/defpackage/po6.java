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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class po6 extends axa implements ax7 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final lc9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final ic9 T;
    public final ic9 U;
    public final ic9 V;
    public boolean W;
    public final ic9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final vl2 f;
    public int f0;
    public double g0;
    public final lm6 h;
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
    public final lc9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public y8d v0;
    public final no6 w;
    public boolean w0;
    public final um6 x;
    public final co6 x0;
    public final no6 y;
    public final kp6 y0;

    public po6(defpackage.kp6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.<init>(kp6, android.content.Context, int):void");
    }

    public static void q(ic9 ic9Var) {
        if (ic9Var != null) {
            ic9Var.M(yle.v0(null, yle.J9, false), "Bubble");
            int i = yle.A6;
            ic9Var.M(yle.v0(null, i, false), "Phone");
            ic9Var.M(yle.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        no6 no6Var = this.y;
        if (no6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (no6Var.getAlpha() != f) {
                no6Var.animate().cancel();
                no6Var.animate().alpha(f).setDuration(150L).start();
            }
        }
    }

    public final void A(int i) {
        ic9 ic9Var = this.T;
        if (ic9Var != null) {
            if (this.W) {
                return;
            }
            this.W = true;
            ic9 ic9Var2 = this.a;
            if (ic9Var2.e0 != ic9Var2.e[0] - 1) {
                ic9Var2.v0 = new io6(this, i, (byte) 0);
                return;
            }
            ic9Var.v0 = new co6(this, (byte) 3);
            lc9 lc9Var = this.s;
            lc9Var.setAutoRepeat(false);
            ic9Var.J(0, false, false);
            lc9Var.setAnimation(ic9Var);
            lc9Var.d();
            return;
        }
        this.y0.R1(i, true);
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
        kp6 kp6Var = this.y0;
        if (kp6Var.J != 0) {
            kp6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            kp6Var.a2(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
            String M0 = fj6.M0(2131751186, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(fj6.M0(2131751964, null), null);
            alertDialog$Builder.g(fj6.M0(2131751258, null), new eo6(this, (byte) 0));
            kp6Var.showDialog(zeVar);
            return false;
        } else {
            this.j0 = false;
            z(true);
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = this.d;
            tLMethod.phone_code_hash = this.c;
            i = ((e) kp6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new bg1((byte) 2), 10);
            u();
            t();
            this.L = null;
            int i3 = ex7.p4;
            byte b = this.l0;
            if (b == 15) {
                ex7.e().n(this, i3);
            } else if (b == 2) {
                nm.D3(false);
                ex7.e().n(this, i3);
            } else if (b == 3) {
                nm.C3(false);
                ex7.e().n(this, ex7.q4);
            }
            this.i0 = false;
            return true;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (this.i0) {
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                if (i == ex7.p4) {
                    vl2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == ex7.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (nm.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            nm.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        apa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        this.j0 = false;
    }

    @Override
    public final void f() {
        int i = ex7.p4;
        byte b = this.l0;
        if (b == 15) {
            ex7.e().n(this, i);
        } else if (b == 2) {
            nm.D3(false);
            ex7.e().n(this, i);
        } else if (b == 3) {
            nm.C3(false);
            ex7.e().n(this, ex7.q4);
        }
        this.i0 = false;
        u();
        t();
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
            return fj6.M0(2131742138, "YourCode");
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
        int i5 = ex7.p4;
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
        kp6 kp6Var = this.y0;
        int i7 = 0;
        if (isEmpty) {
            kp6.U1(this.f, false);
            return;
        }
        int i8 = kp6Var.a;
        if (i8 < 1 || i8 > 4 || !this.f.e) {
            if (!kp6Var.I1() || str3.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b = this.l0;
                if (b == 15) {
                    ex7.e().n(this, i5);
                } else if (b == 2) {
                    nm.D3(false);
                    ex7.e().n(this, i5);
                } else if (b == 3) {
                    ex7.e().n(this, ex7.q4);
                }
                this.i0 = false;
                kp6 kp6Var2 = this.y0;
                byte b2 = kp6Var2.J;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 != 4) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.phone_number = this.d;
                            tLMethod.phone_code = str3;
                            tLMethod.phone_code_hash = this.c;
                            if (this.l0 == 2 && str3.equals(SmsReceiver.e)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            tLMethod.auto_code_entry = z;
                            u();
                            vl2 vl2Var = this.f;
                            vl2Var.e = true;
                            for (im2 im2Var : vl2Var.f) {
                                im2Var.C(0.0f);
                            }
                            i4 = ((e) this.y0).currentAccount;
                            A(ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new do6(this, tLMethod, (byte) 0), 10));
                            this.y0.b2(true, true);
                            return;
                        }
                        this.d = kp6Var2.K;
                        u();
                        vl2 vl2Var2 = this.f;
                        vl2Var2.e = true;
                        im2[] im2VarArr = vl2Var2.f;
                        int length = im2VarArr.length;
                        while (i7 < length) {
                            im2VarArr[i7].C(0.0f);
                            i7++;
                        }
                        if (str3.equals(SmsReceiver.e)) {
                            str2 = "auto";
                        } else {
                            str2 = "manual";
                        }
                        int i9 = SmsReceiver.a;
                        i3 = ((e) this.y0).currentAccount;
                        Utilities.d.b(new xe7(yua.n(i3), this.c, str3, i9, new p(this, str3, str2, (byte) 22), (byte) 27));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.phone_number = this.d;
                    tLMethod2.phone_code = str3;
                    tLMethod2.phone_code_hash = this.c;
                    u();
                    vl2 vl2Var3 = this.f;
                    vl2Var3.e = true;
                    im2[] im2VarArr2 = vl2Var3.f;
                    int length2 = im2VarArr2.length;
                    while (i7 < length2) {
                        im2VarArr2[i7].C(0.0f);
                        i7++;
                    }
                    i2 = ((e) this.y0).currentAccount;
                    A(ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new yj5(this, (byte) 5), 2));
                    this.y0.b2(true, true);
                    return;
                }
                this.d = kp6Var2.K;
                ?? tLMethod3 = new TLMethod();
                tLMethod3.phone_code = str3;
                tLMethod3.phone_code_hash = this.c;
                u();
                vl2 vl2Var4 = this.f;
                vl2Var4.e = true;
                im2[] im2VarArr3 = vl2Var4.f;
                int length3 = im2VarArr3.length;
                while (i7 < length3) {
                    im2VarArr3[i7].C(0.0f);
                    i7++;
                }
                i = ((e) this.y0).currentAccount;
                A(ConnectionsManager.getInstance(i).sendRequest(tLMethod3, new j04(this, tLMethod3, (byte) 22), 2));
            }
        }
    }

    @Override
    public final void j() {
        ic9 ic9Var = this.a;
        if (ic9Var != null) {
            ic9Var.I(0);
        }
        nm.i3(new co6(this, (byte) 0), kp6.G0);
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
            vl2 vl2Var = this.f;
            if (vl2Var.f != null) {
                vl2Var.setText(string2);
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
            bundle.putBundle(mob.j(b, "smsview_params_"), this.L);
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
    public final void m(android.os.Bundle r24, boolean r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            vl2 vl2Var = this.f;
            im2[] im2VarArr = vl2Var.f;
            if (i < im2VarArr.length) {
                vl2Var.postDelayed(new io6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                vl2Var.postDelayed(new dn6(this, runnable, (byte) 7), (im2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        im2[] im2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        vl2 vl2Var = this.f;
        if (vl2Var != null && (im2VarArr = vl2Var.f) != null) {
            for (im2 im2Var : im2VarArr) {
                if (a() && !nm.E1()) {
                    z = false;
                } else {
                    z = true;
                }
                im2Var.setShowSoftInputOnFocusCompat(z);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.x0);
    }

    public final void r() {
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
        this.b0.schedule(new oo6(this, (byte) 0), 0L, 1000L);
    }

    public final void s() {
        if (this.a0 != null) {
            return;
        }
        int i = yle.x6;
        no6 no6Var = this.w;
        ane.X(no6Var, i, null);
        no6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new oo6(this, (byte) 1), 0L, 1000L);
    }

    public final void t() {
        try {
            synchronized (this.d0) {
                Timer timer = this.b0;
                if (timer != null) {
                    timer.cancel();
                    this.b0 = null;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void u() {
        no6 no6Var = this.w;
        int i = yle.x6;
        ane.X(no6Var, i, null);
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
            ug4.g(e, true);
        }
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.y0.J == 1) {
            i = yle.A6;
        } else {
            i = yle.x6;
        }
        int v0 = yle.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(yle.v0(null, yle.J9, false));
        int i2 = yle.A6;
        this.r.setTextColor(yle.v0(null, i2, false));
        byte b = this.l0;
        if (b == 11) {
            int i3 = yle.s6;
            this.N.setTextColor(yle.v0(null, i3, false));
            this.O.setTextColor(yle.v0(null, i3, false));
            int v02 = yle.v0(null, yle.f6, false);
            int i4 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            kp6.B1(this.P, v02, i4, mode);
            this.R = v02;
            int v03 = yle.v0(null, i2, false);
            kp6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(yle.v0(null, i2, false));
        }
        q(this.a);
        q(this.T);
        q(this.U);
        q(this.V);
        vl2 vl2Var = this.f;
        if (vl2Var != null) {
            vl2Var.invalidate();
        }
        no6 no6Var = this.w;
        Integer num = (Integer) no6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(yle.x6);
        }
        no6Var.setTextColor(yle.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(yle.v0(null, yle.k6, false));
        }
        this.I.setTextColor(yle.v0(null, yle.k7, false));
    }

    public final void v(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po6.v(android.content.Context):void");
    }

    public final void w() {
        int i;
        if (!this.j0 && !this.o0) {
            kp6 kp6Var = this.y0;
            if (!kp6Var.x0) {
                this.o0 = true;
                this.w.invalidate();
                this.y.invalidate();
                Bundle bundle = new Bundle();
                bundle.putString("phone", this.b);
                bundle.putString("ephone", this.e);
                bundle.putString("phoneFormated", this.d);
                bundle.putInt("prevType", this.l0);
                this.j0 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.phone_number = this.d;
                tLMethod.phone_code_hash = this.c;
                i = ((e) kp6Var).currentAccount;
                A(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ho6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void x(String str, hac hacVar, jac jacVar, String str2, boolean z) {
        int i;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_code = str;
        tLMethod.phone_code_hash = this.c;
        tLMethod.sim = hacVar;
        tLMethod.status = jacVar;
        i = ((e) this.y0).currentAccount;
        A(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new fo6(this, jacVar, hacVar, str2, z, str, (tmd) tLMethod), 2));
    }

    public final void y() {
        float f;
        vl2 vl2Var = this.f;
        try {
            vl2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            im2[] im2VarArr = vl2Var.f;
            if (i >= im2VarArr.length) {
                break;
            }
            im2VarArr[i].setText("");
            vl2Var.f[i].B(1.0f);
            i++;
        }
        um6 um6Var = this.x;
        if (um6Var.getCurrentView() != this.I) {
            um6Var.showNext();
        }
        vl2Var.f[0].requestFocus();
        if (this.l0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        nm.F3(f, vl2Var, new co6(this, (byte) 7));
        co6 co6Var = this.x0;
        removeCallbacks(co6Var);
        postDelayed(co6Var, 5000L);
        this.w0 = true;
    }

    public final void z(boolean z) {
        if (this.T != null) {
            if (!this.W) {
                return;
            }
            this.W = false;
            this.s.setAutoRepeat(false);
            ic9 ic9Var = this.U;
            ic9Var.G(0);
            ic9Var.O(ic9Var.e[0] - 1, new co6(this, (byte) 1));
            return;
        }
        this.y0.O1(z, true);
    }
}
