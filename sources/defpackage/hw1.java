package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hw1 extends LinearLayout {
    public final rxb a;
    public final mo2 b;
    public final mo2 c;
    public float d;

    public hw1(tm0 tm0Var, sr1 sr1Var, rxb rxbVar, Context context) {
        super(context);
        mo2 mo2Var = new mo2(this);
        this.b = mo2Var;
        mo2 mo2Var2 = new mo2(this);
        this.c = mo2Var2;
        this.a = rxbVar;
        jw1 c = jw1.c(tm0Var, sr1Var, rxbVar, context);
        mo2Var.b = c;
        c.setOnClickListener(new f20((byte) 1));
        h9f.b((jw1) mo2Var.b, 0.065f, 2.0f);
        jw1 c2 = jw1.c(tm0Var, sr1Var, rxbVar, context);
        mo2Var2.b = c2;
        c2.setOnClickListener(new f20((byte) 1));
        h9f.b((jw1) mo2Var2.b, 0.065f, 2.0f);
        a(mo2Var, fi6.M0(2131745903, null), 2131231517, false);
        a(mo2Var2, fi6.M0(2131750541, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((jw1) mo2Var.b, x2f.m(1.0f, 0, 56, 1, -1, 0));
        addView((jw1) mo2Var2.b, x2f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(mo2 mo2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(bm.M(6.0f));
        int i2 = vxb.Gl;
        rxb rxbVar = this.a;
        xyb.X(textView, i2, rxbVar);
        textView.setTypeface(bm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        xyb.x(this, mutate, vxb.Fl, rxbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        mo2Var.c = textView;
        ((jw1) mo2Var.b).addView(textView, x2f.e(-2, -2, 17));
    }

    public final void b(mo2 mo2Var) {
        int i;
        float f = this.d * ((on0) mo2Var.d).e;
        float f2 = (1.0f - f) * (-bm.M(54.0f));
        float interpolation = (1.0f - vo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (mo2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((jw1) mo2Var.b).setTranslationX(interpolation);
        ((jw1) mo2Var.b).setTranslationY(f2);
        ((jw1) mo2Var.b).setAlpha(f);
        jw1 jw1Var = (jw1) mo2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        jw1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (jw1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((jw1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((jw1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
