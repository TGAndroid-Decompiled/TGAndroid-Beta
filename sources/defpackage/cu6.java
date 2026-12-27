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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class cu6 extends h6b implements a38 {
    public final FrameLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final tj9 K;
    public Bundle L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final ImageView P;
    public final ImageView Q;
    public int R;
    public int S;
    public final qj9 T;
    public final qj9 U;
    public final qj9 V;
    public boolean W;
    public final qj9 a;
    public Timer a0;
    public String b;
    public Timer b0;
    public String c;
    public int c0;
    public String d;
    public final Object d0;
    public String e;
    public int e0;
    public final jo2 f;
    public int f0;
    public double g0;
    public final xr6 h;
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
    public final tj9 s;
    public int s0;
    public String t0;
    public Bundle u0;
    public TLRPC.TL_auth_sentCode v0;
    public final au6 w;
    public boolean w0;
    public final hs6 x;
    public final nt6 x0;
    public final au6 y;
    public final xu6 y0;

    public cu6(defpackage.xu6 r33, android.content.Context r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu6.<init>(xu6, android.content.Context, int):void");
    }

    public static void p(qj9 qj9Var) {
        if (qj9Var != null) {
            qj9Var.M(ord.v0(null, ord.J9, false), "Bubble");
            int i = ord.A6;
            qj9Var.M(ord.v0(null, i, false), "Phone");
            qj9Var.M(ord.v0(null, i, false), "Note");
        }
    }

    public void setProblemTextVisible(boolean z) {
        float f;
        au6 au6Var = this.y;
        if (au6Var != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (au6Var.getAlpha() != f) {
                au6Var.animate().cancel();
                au6Var.animate().alpha(f).setDuration(150L).start();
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
        xu6 xu6Var = this.y0;
        if (xu6Var.J != 0) {
            xu6Var.finishFragment();
            return false;
        }
        int i2 = this.n0;
        if (i2 != 0) {
            xu6Var.a2(i2, true, null, true);
            return false;
        } else if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
            String M0 = qo6.M0(2131751186, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(qo6.a0("EditNumberInfo", null, 2131751185, this.b));
            alertDialog$Builder.j(qo6.M0(2131751964, null), null);
            alertDialog$Builder.g(qo6.M0(2131751258, null), new pt6(this, (byte) 0));
            xu6Var.showDialog(dfVar);
            return false;
        } else {
            this.j0 = false;
            y(true);
            ?? tLMethod = new TLMethod();
            tLMethod.phone_number = this.d;
            tLMethod.phone_code_hash = this.c;
            i = ((e) xu6Var).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new cj2((byte) 0), 10);
            t();
            s();
            this.L = null;
            int i3 = e38.p4;
            byte b = this.l0;
            if (b == 15) {
                e38.e().n(this, i3);
            } else if (b == 2) {
                an.D3(false);
                e38.e().n(this, i3);
            } else if (b == 3) {
                an.C3(false);
                e38.e().n(this, e38.q4);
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
            jo2 jo2Var = this.f;
            if (jo2Var.f != null) {
                if (i == e38.p4) {
                    jo2Var.setText(String.valueOf(objArr[0]));
                    h(null);
                } else if (i == e38.q4) {
                    String valueOf = String.valueOf(objArr[0]);
                    if (an.x(this.p0, valueOf)) {
                        if (!this.p0.equals("*")) {
                            this.r0 = valueOf;
                            an.U();
                        }
                        h(valueOf);
                        int i3 = CallReceiver.a;
                        pxa.q().edit().remove("last_call_phone_number").remove("last_call_time").apply();
                    }
                }
            }
        }
    }

    @Override
    public final void e() {
        int i = e38.p4;
        byte b = this.l0;
        if (b == 15) {
            e38.e().n(this, i);
        } else if (b == 2) {
            an.D3(false);
            e38.e().n(this, i);
        } else if (b == 3) {
            an.C3(false);
            e38.e().n(this, e38.q4);
        }
        this.i0 = false;
        t();
        s();
    }

    @Override
    public final void f() {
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
            return qo6.M0(2131742173, "YourCode");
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
        int i5 = e38.p4;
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
        xu6 xu6Var = this.y0;
        int i7 = 0;
        if (isEmpty) {
            xu6.U1(this.f, false);
            return;
        }
        int i8 = xu6Var.a;
        if (i8 < 1 || i8 > 4 || !this.f.e) {
            if (!xu6Var.I1() || str3.equals(SmsReceiver.e)) {
                this.j0 = true;
                byte b = this.l0;
                if (b == 15) {
                    e38.e().n(this, i5);
                } else if (b == 2) {
                    an.D3(false);
                    e38.e().n(this, i5);
                } else if (b == 3) {
                    e38.e().n(this, e38.q4);
                }
                this.i0 = false;
                xu6 xu6Var2 = this.y0;
                byte b2 = xu6Var2.J;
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
                            t();
                            jo2 jo2Var = this.f;
                            jo2Var.e = true;
                            for (wo2 wo2Var : jo2Var.f) {
                                wo2Var.C(0.0f);
                            }
                            i4 = ((e) this.y0).currentAccount;
                            z(ConnectionsManager.getInstance(i4).sendRequest(tLMethod, new ot6(this, tLMethod, (byte) 0), 10));
                            this.y0.b2(true, true);
                            return;
                        }
                        this.d = xu6Var2.K;
                        t();
                        jo2 jo2Var2 = this.f;
                        jo2Var2.e = true;
                        wo2[] wo2VarArr = jo2Var2.f;
                        int length = wo2VarArr.length;
                        while (i7 < length) {
                            wo2VarArr[i7].C(0.0f);
                            i7++;
                        }
                        if (str3.equals(SmsReceiver.e)) {
                            str2 = "auto";
                        } else {
                            str2 = "manual";
                        }
                        int i9 = SmsReceiver.a;
                        i3 = ((e) this.y0).currentAccount;
                        Utilities.d.b(new tk7(c4b.n(i3), this.c, str3, i9, new o(this, str3, str2, (byte) 22), (byte) 27));
                        return;
                    }
                    ?? tLMethod2 = new TLMethod();
                    tLMethod2.phone_number = this.d;
                    tLMethod2.phone_code = str3;
                    tLMethod2.phone_code_hash = this.c;
                    t();
                    jo2 jo2Var3 = this.f;
                    jo2Var3.e = true;
                    wo2[] wo2VarArr2 = jo2Var3.f;
                    int length2 = wo2VarArr2.length;
                    while (i7 < length2) {
                        wo2VarArr2[i7].C(0.0f);
                        i7++;
                    }
                    i2 = ((e) this.y0).currentAccount;
                    z(ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new lk5(this, (byte) 6), 2));
                    this.y0.b2(true, true);
                    return;
                }
                this.d = xu6Var2.K;
                ?? tLMethod3 = new TLMethod();
                tLMethod3.phone_code = str3;
                tLMethod3.phone_code_hash = this.c;
                t();
                jo2 jo2Var4 = this.f;
                jo2Var4.e = true;
                wo2[] wo2VarArr3 = jo2Var4.f;
                int length3 = wo2VarArr3.length;
                while (i7 < length3) {
                    wo2VarArr3[i7].C(0.0f);
                    i7++;
                }
                i = ((e) this.y0).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod3, new l34(this, tLMethod3, (byte) 22), 2));
            }
        }
    }

    @Override
    public final void j() {
        qj9 qj9Var = this.a;
        if (qj9Var != null) {
            qj9Var.I(0);
        }
        an.i3(new nt6(this, (byte) 0), xu6.G0);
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
            jo2 jo2Var = this.f;
            if (jo2Var.f != null) {
                jo2Var.setText(string2);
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
            bundle.putBundle(ayb.i(b, "smsview_params_"), this.L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu6.m(android.os.Bundle, boolean):void");
    }

    public final void o(Runnable runnable) {
        if (this.l0 == 3) {
            runnable.run();
            return;
        }
        int i = 0;
        while (true) {
            jo2 jo2Var = this.f;
            wo2[] wo2VarArr = jo2Var.f;
            if (i < wo2VarArr.length) {
                jo2Var.postDelayed(new vt6(this, i, (byte) 2), i * 75);
                i++;
            } else {
                jo2Var.postDelayed(new dt6(this, runnable, (byte) 5), (wo2VarArr.length * 75) + 400);
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        wo2[] wo2VarArr;
        boolean z;
        super.onConfigurationChanged(configuration);
        jo2 jo2Var = this.f;
        if (jo2Var != null && (wo2VarArr = jo2Var.f) != null) {
            for (wo2 wo2Var : wo2VarArr) {
                if (a() && !an.E1()) {
                    z = false;
                } else {
                    z = true;
                }
                wo2Var.setShowSoftInputOnFocusCompat(z);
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
        this.b0.schedule(new bu6(this, (byte) 0), 0L, 1000L);
    }

    public final void r() {
        if (this.a0 != null) {
            return;
        }
        int i = ord.x6;
        au6 au6Var = this.w;
        qsd.X(au6Var, i, null);
        au6Var.setTag(2131296388, Integer.valueOf(i));
        Timer timer = new Timer();
        this.a0 = timer;
        timer.schedule(new bu6(this, (byte) 1), 0L, 1000L);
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
            mk4.g(e, true);
        }
    }

    public final void t() {
        au6 au6Var = this.w;
        int i = ord.x6;
        qsd.X(au6Var, i, null);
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
            mk4.g(e, true);
        }
    }

    public final void u(android.content.Context r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu6.u(android.content.Context):void");
    }

    @Override
    public final void updateColors() {
        int i;
        if (this.y0.J == 1) {
            i = ord.A6;
        } else {
            i = ord.x6;
        }
        int v0 = ord.v0(null, i, false);
        TextView textView = this.n;
        textView.setTextColor(v0);
        textView.setLinkTextColor(ord.v0(null, ord.J9, false));
        int i2 = ord.A6;
        this.r.setTextColor(ord.v0(null, i2, false));
        byte b = this.l0;
        if (b == 11) {
            int i3 = ord.s6;
            this.N.setTextColor(ord.v0(null, i3, false));
            this.O.setTextColor(ord.v0(null, i3, false));
            int v02 = ord.v0(null, ord.f6, false);
            int i4 = this.R;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            xu6.B1(this.P, v02, i4, mode);
            this.R = v02;
            int v03 = ord.v0(null, i2, false);
            xu6.B1(this.Q, v03, this.S, mode);
            this.S = v03;
            this.M.setTextColor(ord.v0(null, i2, false));
        }
        p(this.a);
        p(this.T);
        p(this.U);
        p(this.V);
        jo2 jo2Var = this.f;
        if (jo2Var != null) {
            jo2Var.invalidate();
        }
        au6 au6Var = this.w;
        Integer num = (Integer) au6Var.getTag();
        if (num == null) {
            num = Integer.valueOf(ord.x6);
        }
        au6Var.setTextColor(ord.v0(null, num.intValue(), false));
        if (b != 15) {
            this.y.setTextColor(ord.v0(null, ord.k6, false));
        }
        this.I.setTextColor(ord.v0(null, ord.k7, false));
    }

    public final void v() {
        int i;
        if (!this.j0 && !this.o0) {
            xu6 xu6Var = this.y0;
            if (!xu6Var.x0) {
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
                i = ((e) xu6Var).currentAccount;
                z(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ut6(this, bundle, (byte) 1), 10));
            }
        }
    }

    public final void w(String str, TL_account.inputSimInfo inputsiminfo, TL_account.inputSimStatus inputsimstatus, String str2, boolean z) {
        int i;
        ?? tLMethod = new TLMethod();
        tLMethod.phone_code = str;
        tLMethod.phone_code_hash = this.c;
        tLMethod.sim = inputsiminfo;
        tLMethod.status = inputsimstatus;
        i = ((e) this.y0).currentAccount;
        z(ConnectionsManager.getInstance(i).sendRequest(tLMethod, new qt6(this, inputsimstatus, inputsiminfo, str2, z, str, (orc) tLMethod), 2));
    }

    public final void x() {
        float f;
        jo2 jo2Var = this.f;
        try {
            jo2Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        int i = 0;
        while (true) {
            wo2[] wo2VarArr = jo2Var.f;
            if (i >= wo2VarArr.length) {
                break;
            }
            wo2VarArr[i].setText("");
            jo2Var.f[i].B(1.0f);
            i++;
        }
        hs6 hs6Var = this.x;
        if (hs6Var.getCurrentView() != this.I) {
            hs6Var.showNext();
        }
        jo2Var.f[0].requestFocus();
        if (this.l0 == 11) {
            f = 3.5f;
        } else {
            f = 10.0f;
        }
        an.F3(f, jo2Var, new nt6(this, (byte) 7));
        nt6 nt6Var = this.x0;
        removeCallbacks(nt6Var);
        postDelayed(nt6Var, 5000L);
        this.w0 = true;
    }

    public final void y(boolean z) {
        if (this.T != null) {
            if (!this.W) {
                return;
            }
            this.W = false;
            this.s.setAutoRepeat(false);
            qj9 qj9Var = this.U;
            qj9Var.G(0);
            qj9Var.O(qj9Var.e[0] - 1, new nt6(this, (byte) 1));
            return;
        }
        this.y0.O1(z, true);
    }

    public final void z(int i) {
        qj9 qj9Var = this.T;
        if (qj9Var != null) {
            if (this.W) {
                return;
            }
            this.W = true;
            qj9 qj9Var2 = this.a;
            if (qj9Var2.e0 != qj9Var2.e[0] - 1) {
                qj9Var2.v0 = new vt6(this, i, (byte) 0);
                return;
            }
            qj9Var.v0 = new nt6(this, (byte) 3);
            tj9 tj9Var = this.s;
            tj9Var.setAutoRepeat(false);
            qj9Var.J(0, false, false);
            tj9Var.setAnimation(qj9Var);
            tj9Var.d();
            return;
        }
        this.y0.R1(i, true);
    }
}
