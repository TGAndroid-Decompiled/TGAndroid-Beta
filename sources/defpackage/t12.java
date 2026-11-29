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
public final class t12 implements uv0 {
    public ValueAnimator a;
    public final k32 b;
    public final String c;
    public final long d;
    public final o22 e;

    public t12(o22 o22Var, k32 k32Var, String str, long j) {
        this.e = o22Var;
        this.b = k32Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final xs0 A() {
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
        int i = this.e.G3;
        iu6 d0 = iu6.d0(i);
        long j = this.d;
        if (!d0.l(j) && !ye7.t1(i).T3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ImageView backButton = this.e.U2.getBackButton();
        if (z) {
            i = 2131231244;
        } else {
            i = 2131231273;
        }
        hm.L3(backButton, i);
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
        o22 o22Var = this.e;
        int i = o22Var.G3;
        e eVar = o22Var.Z1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        k32 k32Var = this.b;
        p pVar = null;
        if (z) {
            ie ieVar = new ie(3, null, o22Var.getContext());
            ieVar.q(150L);
            e0b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ud(ieVar, (byte) 4), new ox1(k32Var, str, (byte) 4));
            hm.t1(k32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ye7.t1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            k32Var.J();
            hm.t1(k32Var);
            rw7 rw7Var = new rw7(eVar.getParentActivity());
            rw7Var.show();
            pVar.a1 = new jf(rw7Var, k32Var, str, (byte) 21);
            pVar.Z0 = o22Var.J0;
            rw7Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        o22 o22Var = this.e;
        RadialProgressView radialProgressView = o22Var.z3;
        jo joVar = o22Var.B3;
        g22 g22Var = o22Var.v2;
        k32 k32Var = this.b;
        if (g22Var == k32Var) {
            if (k32Var.Q || this.c != null) {
                joVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new hn(j, 1.4f, joVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    joVar.setText(spannableStringBuilder);
                } else {
                    joVar.setText(str);
                }
                joVar.setTextColor(i2);
                joVar.setEmojiColor(i2);
                boolean z5 = qw0.R0;
                if (co2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                joVar.setBackground(brb.g0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (o22Var.A3 != z) {
                    o22Var.A3 = z;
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
                    duration.addUpdateListener(new ft1(this, (byte) 2));
                    this.a.addListener(new k12(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (o22Var.y3 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new k12(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        g22 g22Var = this.e.v2;
        k32 k32Var = this.b;
        if (g22Var == k32Var && !k32Var.K.c) {
            k32Var.J();
        }
    }

    @Override
    public final void t(boolean z) {
        int i;
        a8 a8Var = this.b.M;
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
    public final void u(int i, final int i2, boolean z) {
        int i3;
        o22 o22Var = this.e;
        final int i4 = o22Var.D4.b;
        final rw0 rw0Var = new rw0();
        int i5 = 0;
        if (o22Var.U1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        rw0Var.c(rw0Var.a, i3, o22Var.J0);
        o22Var.U1 = z;
        if (z) {
            i5 = i2;
        }
        rw0Var.c(rw0Var.b, i5, o22Var.J0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(r53.f);
        final k32 k32Var = this.b;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = co2.f(floatValue, i4, i2);
                o22 o22Var2 = t12.this.e;
                o22Var2.k4 = f;
                o22Var2.j4 = true;
                x20 x20Var = o22Var2.U2;
                if (x20Var != null) {
                    x20Var.updateColors();
                    x20Var.invalidate();
                }
                o22Var2.D4.a(f);
                i02 i02Var = o22Var2.s3;
                if (i02Var != null) {
                    i02Var.invalidate();
                }
                k32Var.setCustomActionBarBackground(f);
                o22Var2.v2.invalidate();
                o22Var2.o3.invalidate();
                rw0Var.b(x20Var, floatValue);
            }
        });
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        o22 o22Var = this.e;
        if (isEmpty) {
            e eVar = o22Var.Z1;
            if (eVar instanceof zv1) {
                ns1 ns1Var = ((zv1) eVar).a0;
                ns1Var.setFieldText("@" + nec.p(user) + " " + str);
            }
            o22Var.a(true);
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
        bl3 bl3Var = new bl3(bundle);
        rw7 rw7Var = new rw7(o22Var.getContext());
        bl3Var.E2 = new ou((Object) this, (Object) user, (Object) rw7Var, str, (byte) 5);
        rw7Var.show();
        rw7Var.c(bl3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        o22 o22Var = this.e;
        if (o22Var.v2 != this.b) {
            return;
        }
        o22Var.w0(false);
        o22Var.getWindow().setSoftInputMode(48);
        o22Var.dismiss();
        hm.d3(new kd((byte) 10), 150L);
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
