package defpackage;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.p;
public final class v12 implements sv0 {
    public ValueAnimator a;
    public final r32 b;
    public final String c;
    public final long d;
    public final w22 e;

    public v12(w22 w22Var, r32 r32Var, String str, long j) {
        this.e = w22Var;
        this.b = r32Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final us0 A() {
        return null;
    }

    @Override
    public final void b() {
        z();
    }

    @Override
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override
    public final boolean h() {
        int i = this.e.N2;
        hw6 d0 = hw6.d0(i);
        long j = this.d;
        if (!d0.l(j) && !zg7.s1(i).T3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ImageView backButton = this.e.g2.getBackButton();
        int i2 = 2131231275;
        if (z) {
            i = 2131231246;
        } else {
            i = 2131231275;
        }
        ol.M3(backButton, i);
        if (z) {
            i2 = 0;
        }
        this.b.setHeaderBackIcon(i2);
    }

    @Override
    public final void j() {
        z();
    }

    @Override
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        w22 w22Var = this.e;
        int i = w22Var.N2;
        e eVar = w22Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        r32 r32Var = this.b;
        p pVar = null;
        if (z) {
            pd pdVar = new pd(3, null, w22Var.getContext());
            pdVar.q(150L);
            c3b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new bd(pdVar, (byte) 4), new ty1(r32Var, str, (byte) 3));
            ol.u1(r32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            zg7.s1(i).i4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            r32Var.V();
            ol.u1(r32Var);
            jz7 jz7Var = new jz7(eVar.getParentActivity());
            jz7Var.show();
            pVar.a1 = new pe(jz7Var, r32Var, str, (byte) 21);
            pVar.Z0 = w22Var.a;
            jz7Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        w22 w22Var = this.e;
        RadialProgressView radialProgressView = w22Var.G2;
        un unVar = w22Var.I2;
        k22 k22Var = w22Var.H1;
        r32 r32Var = this.b;
        if (k22Var == r32Var) {
            if (r32Var.c0 || this.c != null) {
                unVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new om(j, 1.4f, unVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    unVar.setText(spannableStringBuilder);
                } else {
                    unVar.setText(str);
                }
                unVar.setTextColor(i2);
                unVar.setEmojiColor(i2);
                boolean z5 = ow0.R0;
                if (lo2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                unVar.setBackground(xtb.g0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (w22Var.H2 != z) {
                    w22Var.H2 = z;
                    ValueAnimator valueAnimator = this.a;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f3 = 0.0f;
                        f2 = 1.0f;
                    } else {
                        f2 = 0.0f;
                        f3 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f3, f2).setDuration(250L);
                    this.a = duration;
                    duration.addUpdateListener(new gt1(this, (byte) 2));
                    this.a.addListener(new l12(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (w22Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    ViewPropertyAnimator animate = radialProgressView.animate();
                    if (z3) {
                        f4 = 1.0f;
                    }
                    ViewPropertyAnimator alpha = animate.alpha(f4);
                    if (z3) {
                        f = 1.0f;
                    } else {
                        f = 0.1f;
                    }
                    ViewPropertyAnimator scaleX = alpha.scaleX(f);
                    if (!z3) {
                        f5 = 0.1f;
                    }
                    scaleX.scaleY(f5).setDuration(250L).setListener(new l12(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        k22 k22Var = this.e.H1;
        r32 r32Var = this.b;
        if (k22Var == r32Var && !r32Var.U.c) {
            r32Var.V();
        }
    }

    @Override
    public final void t(boolean z) {
        int i;
        a8 a8Var = this.b.W;
        if (a8Var != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            a8Var.setVisibility(i);
        }
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        int i3;
        w22 w22Var = this.e;
        stb stbVar = w22Var.a;
        if (z) {
            i = -1;
        }
        r32 r32Var = this.b;
        r32Var.setCustomActionBarColorKey(i);
        if (w22Var.H1 != r32Var && w22Var.I1 != r32Var) {
            r32Var.setCustomActionBarBackground(i2);
            r32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = w22Var.J4.b;
        pw0 pw0Var = new pw0();
        int i5 = 0;
        if (w22Var.b1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        pw0Var.c(pw0Var.a, i3, stbVar);
        w22Var.b1 = z;
        if (z) {
            i5 = i2;
        }
        pw0Var.c(pw0Var.b, i5, stbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(j63.f);
        duration.addUpdateListener(new k12(this, i4, i2, r32Var, z, pw0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        w22 w22Var = this.e;
        if (isEmpty) {
            e eVar = w22Var.k1;
            if (eVar instanceof bw1) {
                ns1 ns1Var = ((bw1) eVar).a0;
                ns1Var.setFieldText("@" + mhc.p(user) + " " + str);
            }
            w22Var.W(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        rl3 rl3Var = new rl3(bundle);
        jz7 jz7Var = new jz7(w22Var.getContext());
        rl3Var.E2 = new au((Object) this, (Object) user, (Object) jz7Var, str, (byte) 5);
        jz7Var.show();
        jz7Var.c(rl3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        w22 w22Var = this.e;
        if (w22Var.H1 != this.b) {
            return;
        }
        w22Var.u(false, false);
        w22Var.dismiss();
        ol.e3(new rc((byte) 10), 150L);
    }

    @Override
    public final void a() {
    }

    @Override
    public final void c() {
    }

    @Override
    public final void d(TLRPC.Document document) {
    }

    @Override
    public final void e(String str) {
    }

    @Override
    public final void f(ArrayList arrayList) {
    }

    @Override
    public final void p(boolean z) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void w(boolean z) {
    }

    @Override
    public final void x(int i) {
    }

    @Override
    public final void o(int i, boolean z) {
    }

    @Override
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
