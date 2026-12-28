package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.a;
public final class g7b extends LinearLayout implements uv7 {
    public long a;
    public final int b;
    public final li2 c;
    public SpannableString d;
    public long e;
    public ValueAnimator f;

    public g7b(int i, wie wieVar, Context context) {
        super(context);
        this.e = -1L;
        this.b = i;
        this.a = b6f.h(i).e();
        setOrientation(1);
        setGravity(21);
        TextView textView = new TextView(context);
        int i2 = aje.A6;
        cke.X(textView, i2, wieVar);
        du2.q(13.0f, 1, 2131744608, textView, null);
        textView.setGravity(5);
        textView.setTypeface(nm.o());
        addView(textView, nqh.r(-2, -2, 5));
        li2 li2Var = new li2(this, context, context.getResources().getDrawable(2131232791).mutate());
        this.c = li2Var;
        li2Var.n = true;
        li2Var.getDrawable().r(false, true);
        li2Var.setTypeface(nm.o());
        cke.U(li2Var, i2, wieVar);
        li2Var.setTextSize(nm.M(13.0f));
        li2Var.setGravity(5);
        li2Var.setPadding(nm.M(19.0f), 0, 0, 0);
        addView(li2Var, nqh.t(-2, 20, 5, 0, -2, 0, 0));
        a(false);
        setPadding(nm.M(15.0f), nm.M(4.0f), nm.M(15.0f), nm.M(4.0f));
    }

    public final void a(boolean z) {
        boolean z2;
        long j;
        boolean z3;
        pqc pqcVar;
        int i = this.b;
        o5b v = o5b.v(i, false);
        li2 li2Var = this.c;
        li2Var.a();
        if (this.a == b6f.h(i).e()) {
            z3 = !v.e;
            j = v.m().amount;
        } else {
            egd h = bv0.g(i).h(this.a, false);
            if (h != null && h.status != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (h != null && (pqcVar = h.status) != null) {
                j = pqcVar.current_balance.amount;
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
            ofFloat.addUpdateListener(new k6a(this, (byte) 21));
            this.f.addListener(new jxa(this, (byte) 2));
            this.f.setDuration(320L);
            this.f.setInterpolator(new OvershootInterpolator());
            this.f.start();
        }
        if (z3) {
            if (this.d == null) {
                SpannableString spannableString = new SpannableString("x");
                this.d = spannableString;
                spannableString.setSpan(new th6(nm.M(48.0f), li2Var), 0, this.d.length(), 33);
            }
            li2Var.c(this.d, z, true);
            this.e = -1L;
            return;
        }
        li2Var.setText(ki6.E(j, ' '));
        this.e = j;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.E3) {
            a(true);
        } else if (i == yv7.I3 && ((Long) objArr[0]).longValue() == this.a) {
            a(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(false);
        int i = this.b;
        yv7.f(i).b(this, yv7.E3);
        yv7.f(i).b(this, yv7.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.b;
        yv7.f(i).n(this, yv7.E3);
        yv7.f(i).n(this, yv7.I3);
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
