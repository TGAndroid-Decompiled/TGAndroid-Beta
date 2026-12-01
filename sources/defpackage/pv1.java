package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class pv1 extends LinearLayout {
    public final atb a;
    public final dn2 b;
    public final dn2 c;
    public float d;

    public pv1(wl0 wl0Var, yq1 yq1Var, atb atbVar, Context context) {
        super(context);
        dn2 dn2Var = new dn2(this);
        this.b = dn2Var;
        dn2 dn2Var2 = new dn2(this);
        this.c = dn2Var2;
        this.a = atbVar;
        qv1 c = qv1.c(wl0Var, yq1Var, atbVar, context);
        dn2Var.b = c;
        c.setOnClickListener(new i10((byte) 1));
        g4f.b((qv1) dn2Var.b, 0.065f, 2.0f);
        qv1 c2 = qv1.c(wl0Var, yq1Var, atbVar, context);
        dn2Var2.b = c2;
        c2.setOnClickListener(new i10((byte) 1));
        g4f.b((qv1) dn2Var2.b, 0.065f, 2.0f);
        a(dn2Var, ue6.M0(2131745980, null), 2131231517, false);
        a(dn2Var2, ue6.M0(2131750539, null), 2131231509, true);
        setOrientation(0);
        setClipChildren(false);
        addView((qv1) dn2Var.b, vxe.m(1.0f, 0, 56, 1, -1, 0));
        addView((qv1) dn2Var2.b, vxe.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(dn2 dn2Var, String str, int i, boolean z) {
        Drawable drawable;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(gl.M(21.0f), 0, gl.M(21.0f), 0);
        textView.setCompoundDrawablePadding(gl.M(6.0f));
        int i2 = etb.Ol;
        atb atbVar = this.a;
        cub.X(textView, i2, atbVar);
        textView.setTypeface(gl.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        cub.x(this, mutate, etb.Nl, atbVar, PorterDuff.Mode.MULTIPLY);
        if (z) {
            drawable = mutate;
            mutate = null;
        } else {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, mutate, (Drawable) null);
        dn2Var.c = textView;
        ((qv1) dn2Var.b).addView(textView, vxe.e(-2, -2, 17));
    }

    public final void b(dn2 dn2Var) {
        int i;
        float f = this.d * ((qm0) dn2Var.d).e;
        float f2 = (1.0f - f) * (-gl.M(54.0f));
        float interpolation = (1.0f - tn.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (dn2Var == this.b) {
            interpolation *= -1.0f;
        }
        ((qv1) dn2Var.b).setTranslationX(interpolation);
        ((qv1) dn2Var.b).setTranslationY(f2);
        ((qv1) dn2Var.b).setAlpha(f);
        qv1 qv1Var = (qv1) dn2Var.b;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        qv1Var.setVisibility(i);
    }

    public View getForwardButton() {
        return (qv1) this.c.b;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        b(this.c);
        b(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((qv1) this.c.b).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((qv1) this.b.b).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.d != f) {
            this.d = f;
            b(this.c);
            b(this.b);
        }
    }
}
