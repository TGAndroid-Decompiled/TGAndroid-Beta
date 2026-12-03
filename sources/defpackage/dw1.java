package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class dw1 extends LinearLayout {
    public final stb a;
    public final sn2 b;
    public final sn2 c;
    public float d;

    public dw1(jm0 jm0Var, mr1 mr1Var, stb stbVar, Context context) {
        super(context);
        sn2 sn2Var = new sn2(this);
        this.b = sn2Var;
        sn2 sn2Var2 = new sn2(this);
        this.c = sn2Var2;
        this.a = stbVar;
        ew1 c = ew1.c(jm0Var, mr1Var, stbVar, context);
        sn2Var.b = c;
        c.setOnClickListener(new w10((byte) 1));
        d5f.b((ew1) sn2Var.b, 0.065f, 2.0f);
        ew1 c2 = ew1.c(jm0Var, mr1Var, stbVar, context);
        sn2Var2.b = c2;
        c2.setOnClickListener(new w10((byte) 1));
        d5f.b((ew1) sn2Var2.b, 0.065f, 2.0f);
        a(sn2Var, qf6.M0(2131745975, null), 2131231517, false);
        a(sn2Var2, qf6.M0(2131750539, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((ew1) sn2Var.b, sye.m(1.0f, 0, 56, 1, -1, 0));
        addView((ew1) sn2Var2.b, sye.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(sn2 sn2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(pl.M(21.0f), 0, pl.M(21.0f), 0);
        textView.setCompoundDrawablePadding(pl.M(6.0f));
        int i2 = wtb.Ol;
        stb stbVar = this.a;
        uub.X(textView, i2, stbVar);
        textView.setTypeface(pl.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        uub.x(this, mutate, wtb.Nl, stbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        sn2Var.c = textView;
        ((ew1) sn2Var.b).addView(textView, sye.e(-2, -2, 17));
    }

    public final void b(sn2 sn2Var) {
        int i;
        float f = this.d * ((dn0) sn2Var.d).e;
        float f2 = (1.0f - f) * (-pl.M(54.0f));
        float interpolation = (1.0f - io.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (sn2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((ew1) sn2Var.b).setTranslationX(interpolation);
        ((ew1) sn2Var.b).setTranslationY(f2);
        ((ew1) sn2Var.b).setAlpha(f);
        ew1 ew1Var = (ew1) sn2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        ew1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (ew1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ew1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((ew1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
