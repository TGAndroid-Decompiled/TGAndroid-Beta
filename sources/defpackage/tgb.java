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
public final class tgb extends LinearLayout implements r18 {
    public long a;
    public final int b;
    public final ek2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public tgb(int i, f6c f6cVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = ztc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        xv2.q(13.0f, 1, 2131744679, textView, null);
        textView.setGravity(5);
        textView.setTypeface(cm.o());
        addView(textView, zdf.r(-2, -2, 5));
        ek2 ek2Var = new ek2(this, context, context.getResources().getDrawable(2131232790).mutate());
        this.c = ek2Var;
        ek2Var.n = true;
        ek2Var.getDrawable().r(false, true);
        ek2Var.setTypeface(cm.o());
        m7c.U(ek2Var, i2, f6cVar);
        ek2Var.setTextSize(cm.M(13.0f));
        ek2Var.setGravity(5);
        ek2Var.setPadding(cm.M(19.0f), 0, 0, 0);
        addView(ek2Var, zdf.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(cm.M(15.0f), cm.M(4.0f), cm.M(15.0f), cm.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        afb v = afb.v(i, false);
        ek2 ek2Var = this.c;
        ek2Var.a();
        if (this.a == ztc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = hv0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new vha(this, (byte) 19));
            this.f.addListener(new t79(this, (byte) 28));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new xm6(cm.M(48.0f), ek2Var), 0, this.d.length(), 33);
            }
            ek2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        ek2Var.setText(on6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.B3) {
            a(true);
        } else if (i == v18.F3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        v18.f(i).b(this, v18.B3);
        v18.f(i).b(this, v18.F3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        v18.f(i).n(this, v18.B3);
        v18.f(i).n(this, v18.F3);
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
