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
public final class a22 implements yv0 {
    public ValueAnimator a;
    public final w32 b;
    public final String c;
    public final long d;
    public final b32 e;

    public a22(b32 b32Var, w32 w32Var, String str, long j) {
        this.e = b32Var;
        this.b = w32Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final at0 A() {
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
        yw6 d0 = yw6.d0(i);
        long j = this.d;
        if (!d0.l(j) && !qh7.s1(i).V3.contains(Long.valueOf(j))) {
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
        ul.N3(backButton, i);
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
        b32 b32Var = this.e;
        int i = b32Var.N2;
        e eVar = b32Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        w32 w32Var = this.b;
        p pVar = null;
        if (z) {
            wd wdVar = new wd(3, null, b32Var.getContext());
            wdVar.t(150L);
            x4b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ed(wdVar, (byte) 7), new yy1(w32Var, str, (byte) 3));
            ul.v1(w32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            qh7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            w32Var.V();
            ul.v1(w32Var);
            y08 y08Var = new y08(eVar.getParentActivity());
            y08Var.show();
            pVar.a1 = new we(y08Var, w32Var, str, (byte) 21);
            pVar.Z0 = b32Var.a;
            y08Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        b32 b32Var = this.e;
        RadialProgressView radialProgressView = b32Var.G2;
        ao aoVar = b32Var.I2;
        p22 p22Var = b32Var.H1;
        w32 w32Var = this.b;
        if (p22Var == w32Var) {
            if (w32Var.c0 || this.c != null) {
                aoVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new um(j, 1.4f, aoVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    aoVar.setText(spannableStringBuilder);
                } else {
                    aoVar.setText(str);
                }
                aoVar.setTextColor(i2);
                aoVar.setEmojiColor(i2);
                boolean z5 = uw0.R0;
                if (qo2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                aoVar.setBackground(svb.g0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (b32Var.H2 != z) {
                    b32Var.H2 = z;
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
                    duration.addUpdateListener(new lt1(this, (byte) 2));
                    this.a.addListener(new q12(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (b32Var.F2 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new q12(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        p22 p22Var = this.e.H1;
        w32 w32Var = this.b;
        if (p22Var == w32Var && !w32Var.U.c) {
            w32Var.V();
        }
    }

    @Override
    public final void t(boolean z) {
        int i;
        c8 c8Var = this.b.W;
        if (c8Var != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            c8Var.setVisibility(i);
        }
    }

    @Override
    public final void u(int i, int i2, boolean z) {
        int i3;
        b32 b32Var = this.e;
        nvb nvbVar = b32Var.a;
        if (z) {
            i = -1;
        }
        w32 w32Var = this.b;
        w32Var.setCustomActionBarColorKey(i);
        if (b32Var.H1 != w32Var && b32Var.I1 != w32Var) {
            w32Var.setCustomActionBarBackground(i2);
            w32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = b32Var.J4.b;
        vw0 vw0Var = new vw0();
        int i5 = 0;
        if (b32Var.b1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        vw0Var.c(vw0Var.a, i3, nvbVar);
        b32Var.b1 = z;
        if (z) {
            i5 = i2;
        }
        vw0Var.c(vw0Var.b, i5, nvbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(n63.f);
        duration.addUpdateListener(new p12(this, i4, i2, w32Var, z, vw0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        b32 b32Var = this.e;
        if (isEmpty) {
            e eVar = b32Var.k1;
            if (eVar instanceof gw1) {
                ts1 ts1Var = ((gw1) eVar).a0;
                ts1Var.setFieldText("@" + ijc.p(user) + " " + str);
            }
            b32Var.W(true);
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
        xl3 xl3Var = new xl3(bundle);
        y08 y08Var = new y08(b32Var.getContext());
        xl3Var.E2 = new gu((Object) this, (Object) user, (Object) y08Var, str, (byte) 5);
        y08Var.show();
        y08Var.c(xl3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        b32 b32Var = this.e;
        if (b32Var.H1 != this.b) {
            return;
        }
        b32Var.v(false, false);
        b32Var.dismiss();
        ul.f3(new uc((byte) 10), 150L);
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
