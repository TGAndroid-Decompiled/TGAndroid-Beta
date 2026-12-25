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
public final class shb extends LinearLayout implements r28 {
    public long a;
    public final int b;
    public final fl2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public shb(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = yuc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        yw2.q(13.0f, 1, 2131744608, textView, null);
        textView.setGravity(5);
        textView.setTypeface(cn.o());
        addView(textView, eff.r(-2, -2, 5));
        fl2 fl2Var = new fl2(this, context, context.getResources().getDrawable(2131232791).mutate());
        this.c = fl2Var;
        fl2Var.n = true;
        fl2Var.getDrawable().r(false, true);
        fl2Var.setTypeface(cn.o());
        f8c.U(fl2Var, i2, z6cVar);
        fl2Var.setTextSize(cn.M(13.0f));
        fl2Var.setGravity(5);
        fl2Var.setPadding(cn.M(19.0f), 0, 0, 0);
        addView(fl2Var, eff.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(cn.M(15.0f), cn.M(4.0f), cn.M(15.0f), cn.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        zfb v = zfb.v(i, false);
        fl2 fl2Var = this.c;
        fl2Var.a();
        if (this.a == yuc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = fw0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new nfa(this, (byte) 21));
            this.f.addListener(new rhb(this, (byte) 0));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new do6(cn.M(48.0f), fl2Var), 0, this.d.length(), 33);
            }
            fl2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        fl2Var.setText(uo6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.E3) {
            a(true);
        } else if (i == v28.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        v28.f(i).b(this, v28.E3);
        v28.f(i).b(this, v28.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        v28.f(i).n(this, v28.E3);
        v28.f(i).n(this, v28.I3);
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
