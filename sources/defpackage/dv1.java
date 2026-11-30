package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class dv1 extends LinearLayout {
    public final trb a;
    public final km2 b;
    public final km2 c;
    public float d;

    public dv1(ll0 ll0Var, mq1 mq1Var, trb trbVar, Context context) {
        super(context);
        km2 km2Var = new km2(this);
        this.b = km2Var;
        km2 km2Var2 = new km2(this);
        this.c = km2Var2;
        this.a = trbVar;
        ev1 c = ev1.c(ll0Var, mq1Var, trbVar, context);
        km2Var.b = c;
        c.setOnClickListener(new x00((byte) 1));
        c3f.b((ev1) km2Var.b, 0.065f, 2.0f);
        ev1 c2 = ev1.c(ll0Var, mq1Var, trbVar, context);
        km2Var2.b = c2;
        c2.setOnClickListener(new x00((byte) 1));
        c3f.b((ev1) km2Var2.b, 0.065f, 2.0f);
        a(km2Var, xd6.M0(2131745982, null), 2131231517, false);
        a(km2Var2, xd6.M0(2131750539, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((ev1) km2Var.b, rwe.m(1.0f, 0, 56, 1, -1, 0));
        addView((ev1) km2Var2.b, rwe.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(km2 km2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(hl.M(21.0f), 0, hl.M(21.0f), 0);
        textView.setCompoundDrawablePadding(hl.M(6.0f));
        int i2 = xrb.Ol;
        trb trbVar = this.a;
        vsb.X(textView, i2, trbVar);
        textView.setTypeface(hl.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        vsb.x(this, mutate, xrb.Nl, trbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        km2Var.c = textView;
        ((ev1) km2Var.b).addView(textView, rwe.e(-2, -2, 17));
    }

    public final void b(km2 km2Var) {
        int i;
        float f = this.d * ((fm0) km2Var.d).e;
        float f2 = (1.0f - f) * (-hl.M(54.0f));
        float interpolation = (1.0f - un.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (km2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((ev1) km2Var.b).setTranslationX(interpolation);
        ((ev1) km2Var.b).setTranslationY(f2);
        ((ev1) km2Var.b).setAlpha(f);
        ev1 ev1Var = (ev1) km2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ev1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (ev1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ev1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ev1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
