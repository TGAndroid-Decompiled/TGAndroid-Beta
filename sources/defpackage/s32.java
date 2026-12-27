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
public final class s32 implements kx0 {
    public ValueAnimator a;
    public final n52 b;
    public final String c;
    public final long d;
    public final t42 e;

    public s32(t42 t42Var, n52 n52Var, String str, long j) {
        this.e = t42Var;
        this.b = n52Var;
        this.c = str;
        this.d = j;
    }

    @Override
    public final ou0 A() {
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
        q57 e0 = q57.e0(i);
        long j = this.d;
        if (!e0.m(j) && !kq7.w1(i).Y3.contains(Long.valueOf(j))) {
            return false;
        }
        return true;
    }

    @Override
    public final void i(boolean z) {
        int i;
        ImageView backButton = this.e.j2.getBackButton();
        int i2 = 2131231278;
        if (z) {
            i = 2131231249;
        } else {
            i = 2131231278;
        }
        an.Q3(backButton, i);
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
        t42 t42Var = this.e;
        int i = t42Var.Q2;
        e eVar = t42Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        n52 n52Var = this.b;
        p pVar = null;
        if (z) {
            df dfVar = new df(3, null, t42Var.getContext());
            dfVar.r(150L);
            sgb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(dfVar, (byte) 5), new pw1(n52Var, str, (byte) 5));
            an.x1(n52Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            kq7.w1(i).q4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof doc) {
            pVar = new p((doc) tLObject);
        }
        if (pVar != null) {
            n52Var.V();
            an.x1(n52Var);
            xa8 xa8Var = new xa8(eVar.getParentActivity());
            xa8Var.show();
            pVar.d1 = new dg(xa8Var, n52Var, str, (byte) 21);
            pVar.c1 = t42Var.a;
            xa8Var.c(pVar);
        }
    }

    @Override
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        int i3;
        float f;
        float f2;
        float f3;
        t42 t42Var = this.e;
        RadialProgressView radialProgressView = t42Var.J2;
        ip ipVar = t42Var.L2;
        h42 h42Var = t42Var.K1;
        n52 n52Var = this.b;
        if (h42Var == n52Var) {
            if (n52Var.f0 || this.c != null) {
                ipVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new ao(j, 1.4f, ipVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    ipVar.setText(spannableStringBuilder);
                } else {
                    ipVar.setText(str);
                }
                ipVar.setTextColor(i2);
                ipVar.setEmojiColor(i2);
                boolean z5 = hy0.U0;
                if (gr2.h(i) >= 0.30000001192092896d) {
                    i3 = 301989888;
                } else {
                    i3 = 385875967;
                }
                ipVar.setBackground(ord.e0(i, i3));
                float f4 = 0.0f;
                float f5 = 1.0f;
                if (t42Var.K2 != z) {
                    t42Var.K2 = z;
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
                    duration.addUpdateListener(new vu1(this, (byte) 3));
                    this.a.addListener(new i32(this, z, (byte) 0));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (t42Var.I2 != z3) {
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
                    scaleX.scaleY(f5).setDuration(250L).setListener(new i32(this, z3, (byte) 1)).start();
                }
            }
        }
    }

    @Override
    public final void s() {
        h42 h42Var = this.e.K1;
        n52 n52Var = this.b;
        if (h42Var == n52Var && !n52Var.a0.c) {
            n52Var.V();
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
        t42 t42Var = this.e;
        krd krdVar = t42Var.a;
        if (z) {
            i = -1;
        }
        n52 n52Var = this.b;
        n52Var.setCustomActionBarColorKey(i);
        if (t42Var.K1 != n52Var && t42Var.L1 != n52Var) {
            n52Var.setCustomActionBarBackground(i2);
            n52Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i4 = t42Var.M4.b;
        iy0 iy0Var = new iy0();
        int i5 = 0;
        if (t42Var.e1) {
            i3 = i4;
        } else {
            i3 = 0;
        }
        iy0Var.c(iy0Var.a, i3, krdVar);
        t42Var.e1 = z;
        if (z) {
            i5 = i2;
        }
        iy0Var.c(iy0Var.b, i5, krdVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(d93.f);
        duration.addUpdateListener(new h32(this, i4, i2, n52Var, z, iy0Var));
        duration.start();
    }

    @Override
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        t42 t42Var = this.e;
        if (isEmpty) {
            e eVar = t42Var.n1;
            if (eVar instanceof rx1) {
                eu1 eu1Var = ((rx1) eVar).e0;
                eu1Var.setFieldText("@" + zfe.p(user) + " " + str);
            }
            t42Var.V(true);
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
        zp3 zp3Var = new zp3(bundle);
        xa8 xa8Var = new xa8(t42Var.getContext());
        zp3Var.H2 = new mv((Object) this, (Object) user, (Object) xa8Var, str, (byte) 5);
        xa8Var.show();
        xa8Var.c(zp3Var);
    }

    @Override
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override
    public final void z() {
        t42 t42Var = this.e;
        if (t42Var.K1 != this.b) {
            return;
        }
        t42Var.u(false, false);
        t42Var.dismiss();
        an.i3(new wd((byte) 10), 150L);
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
