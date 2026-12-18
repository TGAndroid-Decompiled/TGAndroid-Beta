package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ax1 extends LinearLayout {
    public final f6c a;
    public final pp2 b;
    public final pp2 c;
    public float d;

    public ax1(jn0 jn0Var, ms1 ms1Var, f6c f6cVar, Context context) {
        super(context);
        pp2 pp2Var = new pp2(this);
        this.b = pp2Var;
        pp2 pp2Var2 = new pp2(this);
        this.c = pp2Var2;
        this.a = f6cVar;
        cx1 c = cx1.c(jn0Var, ms1Var, f6cVar, context);
        pp2Var.b = c;
        c.setOnClickListener(new p20((byte) 1));
        nkf.b((cx1) pp2Var.b, 0.065f, 2.0f);
        cx1 c2 = cx1.c(jn0Var, ms1Var, f6cVar, context);
        pp2Var2.b = c2;
        c2.setOnClickListener(new p20((byte) 1));
        nkf.b((cx1) pp2Var2.b, 0.065f, 2.0f);
        a(pp2Var, on6.M0(2131745867, null), 2131231519, false);
        a(pp2Var2, on6.M0(2131750541, null), 2131231511, true);
        setOrientation(0);
        setClipChildren(false);
        addView((cx1) pp2Var.b, zdf.m(1.0f, 0, 56, 1, -1, 0));
        addView((cx1) pp2Var2.b, zdf.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(pp2 pp2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(cm.M(6.0f));
        int i2 = j6c.Gl;
        f6c f6cVar = this.a;
        m7c.X(textView, i2, f6cVar);
        textView.setTypeface(cm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        m7c.x(this, mutate, j6c.Fl, f6cVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        pp2Var.c = textView;
        ((cx1) pp2Var.b).addView(textView, zdf.e(-2, -2, 17));
    }

    public final void b(pp2 pp2Var) {
        int i;
        float f = this.d * ((fo0) pp2Var.d).e;
        float f2 = (1.0f - f) * (-cm.M(54.0f));
        float interpolation = (1.0f - wo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (pp2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((cx1) pp2Var.b).setTranslationX(interpolation);
        ((cx1) pp2Var.b).setTranslationY(f2);
        ((cx1) pp2Var.b).setAlpha(f);
        cx1 cx1Var = (cx1) pp2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        cx1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (cx1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((cx1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((cx1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
