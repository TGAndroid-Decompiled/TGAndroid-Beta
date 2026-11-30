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
public final class q1b extends LinearLayout implements ap7 {
    public long a;
    public final int b;
    public final zg2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public q1b(int i, kqb kqbVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = pdc.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        ks2.r(13.0f, 1, 2131744804, textView, null);
        textView.setGravity(5);
        textView.setTypeface(gl.o());
        addView(textView, que.r(-2, -2, 5));
        zg2 zg2Var = new zg2(this, context, context.getResources().getDrawable(2131232778).mutate());
        this.c = zg2Var;
        zg2Var.n = true;
        zg2Var.getDrawable().r(false, true);
        zg2Var.setTypeface(gl.o());
        nrb.U(zg2Var, i2, kqbVar);
        zg2Var.setTextSize(gl.M(13.0f));
        zg2Var.setGravity(5);
        zg2Var.setPadding(gl.M(19.0f), 0, 0, 0);
        addView(zg2Var, que.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(gl.M(15.0f), gl.M(4.0f), gl.M(15.0f), gl.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i = this.b;
        wza v = wza.v(i, false);
        zg2 zg2Var = this.c;
        zg2Var.a();
        if (this.a == pdc.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            TLRPC.TL_payments_starsRevenueStats h = kt0.g(i).h(this.a, false);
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
            ofFloat.addUpdateListener(new hoa(this, (byte) 7));
            this.f.addListener(new zq9(this, (byte) 19));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new cc6(gl.M(48.0f), zg2Var), 0, this.d.length(), 33);
            }
            zg2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        zg2Var.setText(sc6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.A3) {
            a(true);
        } else if (i == ep7.E3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        ep7.f(i).b(this, ep7.A3);
        ep7.f(i).b(this, ep7.E3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        ep7.f(i).n(this, ep7.A3);
        ep7.f(i).n(this, ep7.E3);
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
