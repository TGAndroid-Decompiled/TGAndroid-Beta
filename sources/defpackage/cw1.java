package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class cw1 extends LinearLayout {
    public final hvb a;
    public final rn2 b;
    public final rn2 c;
    public float d;

    public cw1(jm0 jm0Var, lr1 lr1Var, hvb hvbVar, Context context) {
        super(context);
        rn2 rn2Var = new rn2(this);
        this.b = rn2Var;
        rn2 rn2Var2 = new rn2(this);
        this.c = rn2Var2;
        this.a = hvbVar;
        dw1 c = dw1.c(jm0Var, lr1Var, hvbVar, context);
        rn2Var.b = c;
        c.setOnClickListener(new w10((byte) 1));
        x6f.b((dw1) rn2Var.b, 0.065f, 2.0f);
        dw1 c2 = dw1.c(jm0Var, lr1Var, hvbVar, context);
        rn2Var2.b = c2;
        c2.setOnClickListener(new w10((byte) 1));
        x6f.b((dw1) rn2Var2.b, 0.065f, 2.0f);
        a(rn2Var, ag6.M0(2131745935, null), 2131231517, false);
        a(rn2Var2, ag6.M0(2131750539, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((dw1) rn2Var.b, j0f.m(1.0f, 0, 56, 1, -1, 0));
        addView((dw1) rn2Var2.b, j0f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(rn2 rn2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
        textView.setCompoundDrawablePadding(pl.M(6.0f));
        int i2 = lvb.Ol;
        hvb hvbVar = this.a;
        jwb.X(textView, i2, hvbVar);
        textView.setTypeface(pl.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        jwb.x(this, mutate, lvb.Nl, hvbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        rn2Var.c = textView;
        ((dw1) rn2Var.b).addView(textView, j0f.e(-2, -2, 17));
    }

    public final void b(rn2 rn2Var) {
        int i;
        float f = this.d * ((dn0) rn2Var.d).e;
        float f2 = (1.0f - f) * (-pl.M(54.0f));
        float interpolation = (1.0f - io.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (rn2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((dw1) rn2Var.b).setTranslationX(interpolation);
        ((dw1) rn2Var.b).setTranslationY(f2);
        ((dw1) rn2Var.b).setAlpha(f);
        dw1 dw1Var = (dw1) rn2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        dw1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (dw1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((dw1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((dw1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
