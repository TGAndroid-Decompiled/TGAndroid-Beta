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
public final class a4b extends LinearLayout implements jr7 {
    public long a;
    public final int b;
    public final th2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public a4b(int i, ysb ysbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = bgc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = ctb.G6;
        aub.X(textView, i2, ysbVar);
        et2.q(13.0f, 1, 2131744804, textView, null);
        textView.setGravity(5);
        textView.setTypeface(gl.o());
        addView(textView, uxe.r(-2, -2, 5));
        th2 th2Var = new th2(this, context, context.getResources().getDrawable(2131232778).mutate());
        this.c = th2Var;
        th2Var.n = true;
        th2Var.getDrawable().r(false, true);
        th2Var.setTypeface(gl.o());
        aub.U(th2Var, i2, ysbVar);
        th2Var.setTextSize(gl.M(13.0f));
        th2Var.setGravity(5);
        th2Var.setPadding(gl.M(19.0f), 0, 0, 0);
        addView(th2Var, uxe.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(gl.M(15.0f), gl.M(4.0f), gl.M(15.0f), gl.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        i2b v = i2b.v(i, false);
        th2 th2Var = this.c;
        th2Var.a();
        if (this.a == bgc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = wt0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new mia(this, (byte) 11));
            this.f.addListener(new ya9(this, (byte) 21));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new ee6(gl.M(48.0f), th2Var), 0, this.d.length(), 33);
            }
            th2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        th2Var.setText(ve6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.z3) {
            a(true);
        } else if (i == nr7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        nr7.f(i).b(this, nr7.z3);
        nr7.f(i).b(this, nr7.D3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        nr7.f(i).n(this, nr7.z3);
        nr7.f(i).n(this, nr7.D3);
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
