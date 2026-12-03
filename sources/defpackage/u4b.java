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
public final class u4b extends LinearLayout implements as7 {
    public long a;
    public final int b;
    public final hi2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public u4b(int i, stb stbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = ygc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = wtb.G6;
        uub.X(textView, i2, stbVar);
        zt2.q(13.0f, 1, 2131744796, textView, null);
        textView.setGravity(5);
        textView.setTypeface(pl.o());
        addView(textView, sye.r(-2, -2, 5));
        hi2 hi2Var = new hi2(this, context, context.getResources().getDrawable(2131232779).mutate());
        this.c = hi2Var;
        hi2Var.n = true;
        hi2Var.getDrawable().r(false, true);
        hi2Var.setTypeface(pl.o());
        uub.U(hi2Var, i2, stbVar);
        hi2Var.setTextSize(pl.M(13.0f));
        hi2Var.setGravity(5);
        hi2Var.setPadding(pl.M(19.0f), 0, 0, 0);
        addView(hi2Var, sye.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(pl.M(15.0f), pl.M(4.0f), pl.M(15.0f), pl.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        c3b v = c3b.v(i, false);
        hi2 hi2Var = this.c;
        hi2Var.a();
        if (this.a == ygc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = ju0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new dja(this, (byte) 11));
            this.f.addListener(new rb9(this, (byte) 21));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new ze6(pl.M(48.0f), hi2Var), 0, this.d.length(), 33);
            }
            hi2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        hi2Var.setText(qf6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.z3) {
            a(true);
        } else if (i == es7.D3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        es7.f(i).b(this, es7.z3);
        es7.f(i).b(this, es7.D3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        es7.f(i).n(this, es7.z3);
        es7.f(i).n(this, es7.D3);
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
