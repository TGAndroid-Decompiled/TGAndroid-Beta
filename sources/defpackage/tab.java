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
public final class tab extends LinearLayout implements tw7 {
    public long a;
    public final int b;
    public final bj2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public tab(int i, k0c k0cVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = znc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = p0c.A6;
        r1c.X(textView, i2, k0cVar);
        xu2.p(13.0f, 1, 2131744636, textView, null);
        textView.setGravity(5);
        textView.setTypeface(bm.o());
        addView(textView, o6f.r(-2, -2, 5));
        bj2 bj2Var = new bj2(this, context, context.getResources().getDrawable(2131232790).mutate());
        this.c = bj2Var;
        bj2Var.n = true;
        bj2Var.getDrawable().r(false, true);
        bj2Var.setTypeface(bm.o());
        r1c.U(bj2Var, i2, k0cVar);
        bj2Var.setTextSize(bm.M(13.0f));
        bj2Var.setGravity(5);
        bj2Var.setPadding(bm.M(19.0f), 0, 0, 0);
        addView(bj2Var, o6f.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(bm.M(15.0f), bm.M(4.0f), bm.M(15.0f), bm.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        a9b v = a9b.v(i, false);
        bj2 bj2Var = this.c;
        bj2Var.a();
        if (this.a == znc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = pu0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new bca(this, (byte) 18));
            this.f.addListener(new o29(this, (byte) 28));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new fi6(bm.M(48.0f), bj2Var), 0, this.d.length(), 33);
            }
            bj2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        bj2Var.setText(wi6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.E3) {
            a(true);
        } else if (i == xw7.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        xw7.f(i).b(this, xw7.E3);
        xw7.f(i).b(this, xw7.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        xw7.f(i).n(this, xw7.E3);
        xw7.f(i).n(this, xw7.I3);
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
