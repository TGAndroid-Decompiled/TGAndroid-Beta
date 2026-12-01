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
public final class i12 implements gv0 {
    public ValueAnimator a;
    public final e32 b;
    public final String c;
    public final long d;
    public final j22 e;

    public i12(j22 j22Var, e32 e32Var, String str, long j) {
        this.e = j22Var;
        this.b = e32Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final is0 A() {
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
        ov6 d0 = ov6.d0(i);
        long j = this.d;
        if (!d0.l(j) && !fg7.s1(i).T3.contains(Long.valueOf(j))) {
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
        gl.M3(backButton, i);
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
        j22 j22Var = this.e;
        int i = j22Var.N2;
        e eVar = j22Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        e32 e32Var = this.b;
        p pVar = null;
        if (z) {
            hd hdVar = new hd(3, null, j22Var.getContext());
            hdVar.q(150L);
            i2b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new tc(hdVar, (byte) 4), new gy1(e32Var, str, (byte) 3));
            gl.u1(e32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            fg7.s1(i).j4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            e32Var.V();
            gl.u1(e32Var);
            sy7 sy7Var = new sy7(eVar.getParentActivity());
            sy7Var.show();
            pVar.a1 = new he(sy7Var, e32Var, str, (byte) 21);
            pVar.Z0 = j22Var.a;
            sy7Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        j22 j22Var = this.e;
        RadialProgressView radialProgressView = j22Var.G2;
        hn hnVar = j22Var.I2;
        x12 x12Var = j22Var.H1;
        e32 e32Var = this.b;
        if (x12Var == e32Var) {
            if (e32Var.c0 || this.c != null) {
                hnVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new gm(j, 1.4f, hnVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    hnVar.setText(spannableStringBuilder);
                } else {
                    hnVar.setText(str);
                }
                hnVar.setTextColor(i2);
                hnVar.setEmojiColor(i2);
                boolean z5 = cw0.R0;
                if (yn2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                hnVar.setBackground(ctb.g0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (j22Var.H2 != z) {
                    j22Var.H2 = z;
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
                    duration.addUpdateListener(new ts1(this, (byte) 2));
                    this.a.addListener(new y02(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (j22Var.F2 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new y02(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        x12 x12Var = this.e.H1;
        e32 e32Var = this.b;
        if (x12Var == e32Var && !e32Var.U.c) {
            e32Var.V();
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
        j22 j22Var = this.e;
        ysb ysbVar = j22Var.a;
        if (z) {
            i = -1;
        }
        e32 e32Var = this.b;
        e32Var.setCustomActionBarColorKey(i);
        if (j22Var.H1 != e32Var && j22Var.I1 != e32Var) {
            e32Var.setCustomActionBarBackground(i2);
            e32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = j22Var.J4.b;
        dw0 dw0Var = new dw0();
        int i5 = 0;
        if (j22Var.b1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        dw0Var.c(dw0Var.a, i3, ysbVar);
        j22Var.b1 = z;
        if (z) {
            i5 = i2;
        }
        dw0Var.c(dw0Var.b, i5, ysbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(q53.f);
        duration.addUpdateListener(new x02(this, i4, i2, e32Var, z, dw0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        j22 j22Var = this.e;
        if (isEmpty) {
            e eVar = j22Var.k1;
            if (eVar instanceof ov1) {
                as1 as1Var = ((ov1) eVar).a0;
                as1Var.setFieldText("@" + ogc.p(user) + " " + str);
            }
            j22Var.W(true);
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
        yk3 yk3Var = new yk3(bundle);
        sy7 sy7Var = new sy7(j22Var.getContext());
        yk3Var.E2 = new nt((Object) this, (Object) user, (Object) sy7Var, str, (byte) 5);
        sy7Var.show();
        sy7Var.c(yk3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        j22 j22Var = this.e;
        if (j22Var.H1 != this.b) {
            return;
        }
        j22Var.u(false, false);
        j22Var.dismiss();
        gl.e3(new jc((byte) 10), 150L);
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
