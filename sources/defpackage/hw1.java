package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class hw1 extends LinearLayout {
    public final nvb a;
    public final vn2 b;
    public final vn2 c;
    public float d;

    public hw1(nm0 nm0Var, rr1 rr1Var, nvb nvbVar, Context context) {
        super(context);
        vn2 vn2Var = new vn2(this);
        this.b = vn2Var;
        vn2 vn2Var2 = new vn2(this);
        this.c = vn2Var2;
        this.a = nvbVar;
        iw1 c = iw1.c(nm0Var, rr1Var, nvbVar, context);
        vn2Var.b = c;
        c.setOnClickListener(new b20((byte) 1));
        b7f.b((iw1) vn2Var.b, 0.065f, 2.0f);
        iw1 c2 = iw1.c(nm0Var, rr1Var, nvbVar, context);
        vn2Var2.b = c2;
        c2.setOnClickListener(new b20((byte) 1));
        b7f.b((iw1) vn2Var2.b, 0.065f, 2.0f);
        a(vn2Var, fg6.M0(2131745936, null), 2131231517, false);
        a(vn2Var2, fg6.M0(2131750540, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((iw1) vn2Var.b, n0f.m(1.0f, 0, 56, 1, -1, 0));
        addView((iw1) vn2Var2.b, n0f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(vn2 vn2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(ul.M(21.0f), 0, ul.M(21.0f), 0);
        textView.setCompoundDrawablePadding(ul.M(6.0f));
        int i2 = svb.Ml;
        nvb nvbVar = this.a;
        qwb.X(textView, i2, nvbVar);
        textView.setTypeface(ul.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        qwb.x(this, mutate, svb.Ll, nvbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        vn2Var.c = textView;
        ((iw1) vn2Var.b).addView(textView, n0f.e(-2, -2, 17));
    }

    public final void b(vn2 vn2Var) {
        int i;
        float f = this.d * ((in0) vn2Var.d).e;
        float f2 = (1.0f - f) * (-ul.M(54.0f));
        float interpolation = (1.0f - no.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (vn2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((iw1) vn2Var.b).setTranslationX(interpolation);
        ((iw1) vn2Var.b).setTranslationY(f2);
        ((iw1) vn2Var.b).setAlpha(f);
        iw1 iw1Var = (iw1) vn2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        iw1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (iw1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((iw1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((iw1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
