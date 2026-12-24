package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class rib extends LinearLayout implements f38 {
    public long a;
    public final int b;
    public final hl2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public rib(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = hwc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = l8c.A6;
        n9c.X(textView, i2, h8cVar);
        ax2.q(13.0f, 1, 2131744605, textView, null);
        textView.setGravity(5);
        textView.setTypeface(cn.o());
        addView(textView, mgf.r(-2, -2, 5));
        hl2 hl2Var = new hl2(this, context, context.getResources().getDrawable(2131232791).mutate());
        this.c = hl2Var;
        hl2Var.n = true;
        hl2Var.getDrawable().r(false, true);
        hl2Var.setTypeface(cn.o());
        n9c.U(hl2Var, i2, h8cVar);
        hl2Var.setTextSize(cn.M(13.0f));
        hl2Var.setGravity(5);
        hl2Var.setPadding(cn.M(19.0f), 0, 0, 0);
        addView(hl2Var, mgf.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(cn.M(15.0f), cn.M(4.0f), cn.M(15.0f), cn.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        ygb v = ygb.v(i, false);
        hl2 hl2Var = this.c;
        hl2Var.a();
        if (this.a == hwc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = gw0.g(i).h(this.a, false);
            if (h != null && h.status != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (h != null && (tL_starsRevenueStatus = h.status) != null) {
                j = tL_starsRevenueStatus.current_balance.amount;
            } else {
                j = 0;
            }
            z3 = z2;
        }
        long j2 = this.e;
        if (j > j2 && j2 != -1) {
            ValueAnimator valueAnimator = this.f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.9f, 1.0f);
            this.f = ofFloat;
            ofFloat.addUpdateListener(new mia(this, (byte) 20));
            this.f.addListener(new qib(this, (byte) 0));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new go6(cn.M(48.0f), hl2Var), 0, this.d.length(), 33);
            }
            hl2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        hl2Var.setText(xo6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.E3) {
            a(true);
        } else if (i == j38.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        j38.f(i).b(this, j38.E3);
        j38.f(i).b(this, j38.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        j38.f(i).n(this, j38.E3);
        j38.f(i).n(this, j38.I3);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(a.getCurrentActionBarHeight(), 1073741824));
    }

    public void setDialogId(long j) {
        if (this.a != j) {
            this.a = j;
            a(true);
        }
    }
}
