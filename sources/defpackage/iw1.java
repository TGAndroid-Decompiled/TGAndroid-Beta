package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class iw1 extends LinearLayout {
    public final ewb a;
    public final ao2 b;
    public final ao2 c;
    public float d;

    public iw1(tm0 tm0Var, ur1 ur1Var, ewb ewbVar, Context context) {
        super(context);
        ao2 ao2Var = new ao2(this);
        this.b = ao2Var;
        ao2 ao2Var2 = new ao2(this);
        this.c = ao2Var2;
        this.a = ewbVar;
        jw1 c = jw1.c(tm0Var, ur1Var, ewbVar, context);
        ao2Var.b = c;
        c.setOnClickListener(new f20((byte) 1));
        n7f.b((jw1) ao2Var.b, 0.065f, 2.0f);
        jw1 c2 = jw1.c(tm0Var, ur1Var, ewbVar, context);
        ao2Var2.b = c2;
        c2.setOnClickListener(new f20((byte) 1));
        n7f.b((jw1) ao2Var2.b, 0.065f, 2.0f);
        a(ao2Var, jh6.M0(2131745919, null), 2131231517, false);
        a(ao2Var2, jh6.M0(2131750541, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((jw1) ao2Var.b, b1f.m(1.0f, 0, 56, 1, -1, 0));
        addView((jw1) ao2Var2.b, b1f.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(ao2 ao2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(am.M(21.0f), 0, am.M(21.0f), 0);
        textView.setCompoundDrawablePadding(am.M(6.0f));
        int i2 = jwb.Ml;
        ewb ewbVar = this.a;
        hxb.X(textView, i2, ewbVar);
        textView.setTypeface(am.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        hxb.x(this, mutate, jwb.Ll, ewbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        ao2Var.c = textView;
        ((jw1) ao2Var.b).addView(textView, b1f.e(-2, -2, 17));
    }

    public final void b(ao2 ao2Var) {
        int i;
        float f = this.d * ((on0) ao2Var.d).e;
        float f2 = (1.0f - f) * (-am.M(54.0f));
        float interpolation = (1.0f - uo.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (ao2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((jw1) ao2Var.b).setTranslationX(interpolation);
        ((jw1) ao2Var.b).setTranslationY(f2);
        ((jw1) ao2Var.b).setAlpha(f);
        jw1 jw1Var = (jw1) ao2Var.b;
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
