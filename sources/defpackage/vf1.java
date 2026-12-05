package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class vf1 extends FrameLayout {
    public static final int f = 0;
    public final ya6 a;
    public final uf1 b;
    public Integer c;
    public ValueAnimator d;
    public final wf1 e;

    public vf1(wf1 wf1Var, Activity activity) {
        super(activity);
        int i;
        this.e = wf1Var;
        wf1Var.G = this;
        setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(17.0f));
        setClipChildren(false);
        ya6 ya6Var = new ya6(activity, null);
        this.a = ya6Var;
        ya6Var.setTextSize(1, 15.0f);
        int i2 = lvb.F6;
        jwb.X(ya6Var, i2, null);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ya6Var.setGravity(i);
        int i3 = lvb.J6;
        jwb.G(ya6Var, i3, null);
        int i4 = lvb.K6;
        jwb.C(ya6Var, i4, null);
        ya6Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        uf1 uf1Var = new uf1((byte) 0, activity, this);
        wf1Var.H = uf1Var;
        this.b = uf1Var;
        uf1Var.setTextSize(1, 15.0f);
        jwb.X(uf1Var, i2, null);
        uf1Var.setGravity(ag6.a0 ? 5 : 3);
        jwb.G(uf1Var, i3, null);
        jwb.C(uf1Var, i4, null);
        uf1Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        addView(ya6Var, j0f.e(-1, -2, 48));
        addView(uf1Var, j0f.e(-1, -2, 48));
        if (wf1Var.y != 0) {
            String M0 = ag6.M0(2131752911, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new vfc("https://fragment.com", (cub) null), indexOf, lastIndexOf - 1, 33);
            }
            ya6Var.setText(spannableStringBuilder);
            return;
        }
        ya6Var.setText(pl.U2(ag6.M0(2131743256, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        uf1 uf1Var = this.b;
        if (uf1Var.getVisibility() == 0) {
            uf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        if (num == null) {
            intValue = getMeasuredHeight();
        } else {
            intValue = num.intValue();
        }
        final int i2 = intValue;
        int M = pl.M(27.0f);
        ya6 ya6Var = this.a;
        int height = ya6Var.getHeight() + M;
        if (uf1Var.getVisibility() == 0 && !TextUtils.isEmpty(uf1Var.getText())) {
            i = pl.M(8.0f) + uf1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = ya6Var.getTranslationY();
        if (uf1Var.getVisibility() == 0 && !TextUtils.isEmpty(uf1Var.getText())) {
            f2 = pl.M(8.0f) + uf1Var.getMeasuredHeight();
        } else {
            f2 = 0.0f;
        }
        final float f3 = f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                vf1 vf1Var = vf1.this;
                vf1Var.a.setTranslationY(pl.T1(translationY, f3, floatValue));
                vf1Var.c = Integer.valueOf(pl.W1(floatValue, i2, i3));
                vf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(j63.h);
        this.d.start();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Integer num = this.c;
        if (num != null) {
            i2 = View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
