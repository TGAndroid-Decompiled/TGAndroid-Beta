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
public final class c32 implements qw0 {
    public ValueAnimator a;
    public final x42 b;
    public final String c;
    public final long d;
    public final d42 e;

    public c32(d42 d42Var, x42 x42Var, String str, long j) {
        this.e = d42Var;
        this.b = x42Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final tt0 A() {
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
        int i = this.e.Q2;
        l47 d0 = l47.d0(i);
        long j = this.d;
        if (!d0.l(j) && !ep7.s1(i).Y3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ImageView backButton = this.e.j2.getBackButton();
        int i2 = 2131231277;
        if (z) {
            i = 2131231248;
        } else {
            i = 2131231277;
        }
        cm.O3(backButton, i);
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
        d42 d42Var = this.e;
        int i = d42Var.Q2;
        e eVar = d42Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        x42 x42Var = this.b;
        p pVar = null;
        if (z) {
            ee eeVar = new ee(3, null, d42Var.getContext());
            eeVar.r(150L);
            afb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(eeVar, (byte) 5), new py1(x42Var, str, (byte) 4));
            cm.w1(x42Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ep7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            x42Var.V();
            cm.w1(x42Var);
            m98 m98Var = new m98(eVar.getParentActivity());
            m98Var.show();
            pVar.d1 = new df(m98Var, x42Var, str, (byte) 21);
            pVar.c1 = d42Var.a;
            m98Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        d42 d42Var = this.e;
        RadialProgressView radialProgressView = d42Var.J2;
        ko koVar = d42Var.L2;
        r32 r32Var = d42Var.K1;
        x42 x42Var = this.b;
        if (r32Var == x42Var) {
            if (x42Var.f0 || this.c != null) {
                koVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new cn(j, 1.4f, koVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    koVar.setText(spannableStringBuilder);
                } else {
                    koVar.setText(str);
                }
                koVar.setTextColor(i2);
                koVar.setEmojiColor(i2);
                boolean z5 = nx0.U0;
                if (lq2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                koVar.setBackground(j6c.d0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (d42Var.K2 != z) {
                    d42Var.K2 = z;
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
                    duration.addUpdateListener(new h12(this, (byte) 2));
                    this.a.addListener(new s22(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (d42Var.I2 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new s22(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        r32 r32Var = this.e.K1;
        x42 x42Var = this.b;
        if (r32Var == x42Var && !x42Var.a0.c) {
            x42Var.V();
        }
    }

    @Override
    public final void t(boolean z) {
        int i;
        c8 c8Var = this.b.c0;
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
        d42 d42Var = this.e;
        f6c f6cVar = d42Var.a;
        if (z) {
            i = -1;
        }
        x42 x42Var = this.b;
        x42Var.setCustomActionBarColorKey(i);
        if (d42Var.K1 != x42Var && d42Var.L1 != x42Var) {
            x42Var.setCustomActionBarBackground(i2);
            x42Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = d42Var.M4.b;
        ox0 ox0Var = new ox0();
        int i5 = 0;
        if (d42Var.e1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        ox0Var.c(ox0Var.a, i3, f6cVar);
        d42Var.e1 = z;
        if (z) {
            i5 = i2;
        }
        ox0Var.c(ox0Var.b, i5, f6cVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(i83.f);
        duration.addUpdateListener(new r22(this, i4, i2, x42Var, z, ox0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        d42 d42Var = this.e;
        if (isEmpty) {
            e eVar = d42Var.n1;
            if (eVar instanceof zw1) {
                ot1 ot1Var = ((zw1) eVar).d0;
                ot1Var.setFieldText("@" + muc.p(user) + " " + str);
            }
            d42Var.V(true);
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
        bp3 bp3Var = new bp3(bundle);
        m98 m98Var = new m98(d42Var.getContext());
        bp3Var.H2 = new ou((Object) this, (Object) user, (Object) m98Var, str, (byte) 5);
        m98Var.show();
        m98Var.c(bp3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        d42 d42Var = this.e;
        if (d42Var.K1 != this.b) {
            return;
        }
        d42Var.u(false, false);
        d42Var.dismiss();
        cm.g3(new vc((byte) 10), 150L);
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
