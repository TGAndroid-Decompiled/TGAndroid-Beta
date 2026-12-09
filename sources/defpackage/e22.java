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
public final class e22 implements dw0 {
    public ValueAnimator a;
    public final a42 b;
    public final String c;
    public final long d;
    public final f32 e;

    public e22(f32 f32Var, a42 a42Var, String str, long j) {
        this.e = f32Var;
        this.b = a42Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final ft0 A() {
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
        dy6 d0 = dy6.d0(i);
        long j = this.d;
        if (!d0.l(j) && !xi7.s1(i).V3.contains(Long.valueOf(j))) {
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
        bm.O3(backButton, i);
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
        f32 f32Var = this.e;
        int i = f32Var.N2;
        e eVar = f32Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        a42 a42Var = this.b;
        p pVar = null;
        if (z) {
            de deVar = new de(3, null, f32Var.getContext());
            deVar.r(150L);
            s5b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 5), new xx1(a42Var, str, (byte) 4));
            bm.w1(a42Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            xi7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            a42Var.V();
            bm.w1(a42Var);
            d28 d28Var = new d28(eVar.getParentActivity());
            d28Var.show();
            pVar.a1 = new cf(d28Var, a42Var, str, (byte) 21);
            pVar.Z0 = f32Var.a;
            d28Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        f32 f32Var = this.e;
        RadialProgressView radialProgressView = f32Var.G2;
        io ioVar = f32Var.I2;
        t22 t22Var = f32Var.H1;
        a42 a42Var = this.b;
        if (t22Var == a42Var) {
            if (a42Var.c0 || this.c != null) {
                ioVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new bn(j, 1.4f, ioVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    ioVar.setText(spannableStringBuilder);
                } else {
                    ioVar.setText(str);
                }
                ioVar.setTextColor(i2);
                ioVar.setEmojiColor(i2);
                boolean z5 = zw0.R0;
                if (vo2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                ioVar.setBackground(nwb.g0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (f32Var.H2 != z) {
                    f32Var.H2 = z;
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
                    duration.addUpdateListener(new eq1(this, (byte) 3));
                    this.a.addListener(new u12(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (f32Var.F2 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new u12(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        t22 t22Var = this.e.H1;
        a42 a42Var = this.b;
        if (t22Var == a42Var && !a42Var.U.c) {
            a42Var.V();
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
        f32 f32Var = this.e;
        iwb iwbVar = f32Var.a;
        if (z) {
            i = -1;
        }
        a42 a42Var = this.b;
        a42Var.setCustomActionBarColorKey(i);
        if (f32Var.H1 != a42Var && f32Var.I1 != a42Var) {
            a42Var.setCustomActionBarBackground(i2);
            a42Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = f32Var.J4.b;
        ax0 ax0Var = new ax0();
        int i5 = 0;
        if (f32Var.b1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        ax0Var.c(ax0Var.a, i3, iwbVar);
        f32Var.b1 = z;
        if (z) {
            i5 = i2;
        }
        ax0Var.c(ax0Var.b, i5, iwbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(t63.f);
        duration.addUpdateListener(new t12(this, i4, i2, a42Var, z, ax0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        f32 f32Var = this.e;
        if (isEmpty) {
            e eVar = f32Var.k1;
            if (eVar instanceof kw1) {
                ys1 ys1Var = ((kw1) eVar).a0;
                ys1Var.setFieldText("@" + bkc.p(user) + " " + str);
            }
            f32Var.W(true);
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
        bm3 bm3Var = new bm3(bundle);
        d28 d28Var = new d28(f32Var.getContext());
        bm3Var.E2 = new lu((Object) this, (Object) user, (Object) d28Var, str, (byte) 5);
        d28Var.show();
        d28Var.c(bm3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        f32 f32Var = this.e;
        if (f32Var.H1 != this.b) {
            return;
        }
        f32Var.v(false, false);
        f32Var.dismiss();
        bm.g3(new vc((byte) 10), 150L);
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
