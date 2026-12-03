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
public final class t4b extends LinearLayout implements zr7 {
    public long a;
    public final int b;
    public final gi2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public t4b(int i, rtb rtbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = xgc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        wt2.r(13.0f, 1, 2131744798, textView, null);
        textView.setGravity(5);
        textView.setTypeface(ol.o());
        addView(textView, sye.r(-2, -2, 5));
        gi2 gi2Var = new gi2(this, context, context.getResources().getDrawable(2131232779).mutate());
        this.c = gi2Var;
        gi2Var.n = true;
        gi2Var.getDrawable().r(false, true);
        gi2Var.setTypeface(ol.o());
        uub.U(gi2Var, i2, rtbVar);
        gi2Var.setTextSize(ol.M(13.0f));
        gi2Var.setGravity(5);
        gi2Var.setPadding(ol.M(19.0f), 0, 0, 0);
        addView(gi2Var, sye.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(ol.M(15.0f), ol.M(4.0f), ol.M(15.0f), ol.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        b3b v = b3b.v(i, false);
        gi2 gi2Var = this.c;
        gi2Var.a();
        if (this.a == xgc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = iu0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new cja(this, (byte) 11));
            this.f.addListener(new qb9(this, (byte) 21));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new xe6(ol.M(48.0f), gi2Var), 0, this.d.length(), 33);
            }
            gi2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        gi2Var.setText(of6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.z3) {
            a(true);
        } else if (i == ds7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        ds7.f(i).b(this, ds7.z3);
        ds7.f(i).b(this, ds7.D3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        ds7.f(i).n(this, ds7.z3);
        ds7.f(i).n(this, ds7.D3);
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
