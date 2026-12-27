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
public final class kib extends LinearLayout implements a38 {
    public long a;
    public final int b;
    public final yk2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public kib(int i, krd krdVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = mfe.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        sw2.q(13.0f, 1, 2131744608, textView, null);
        textView.setGravity(5);
        textView.setTypeface(an.o());
        addView(textView, tzg.r(-2, -2, 5));
        yk2 yk2Var = new yk2(this, context, context.getResources().getDrawable(2131232791).mutate());
        this.c = yk2Var;
        yk2Var.n = true;
        yk2Var.getDrawable().r(false, true);
        yk2Var.setTypeface(an.o());
        qsd.U(yk2Var, i2, krdVar);
        yk2Var.setTextSize(an.M(13.0f));
        yk2Var.setGravity(5);
        yk2Var.setPadding(an.M(19.0f), 0, 0, 0);
        addView(yk2Var, tzg.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(an.M(15.0f), an.M(4.0f), an.M(15.0f), an.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        sgb v = sgb.v(i, false);
        yk2 yk2Var = this.c;
        yk2Var.a();
        if (this.a == mfe.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = bw0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new fga(this, (byte) 21));
            this.f.addListener(new wcb(this, (byte) 1));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new zn6(an.M(48.0f), yk2Var), 0, this.d.length(), 33);
            }
            yk2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        yk2Var.setText(qo6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.E3) {
            a(true);
        } else if (i == e38.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        e38.f(i).b(this, e38.E3);
        e38.f(i).b(this, e38.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        e38.f(i).n(this, e38.E3);
        e38.f(i).n(this, e38.I3);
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
