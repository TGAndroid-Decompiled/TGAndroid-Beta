package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class vf1 extends FrameLayout {
    public static final int f = 0;
    public final na6 a;
    public final uf1 b;
    public Integer c;
    public ValueAnimator d;
    public final wf1 e;

    public vf1(wf1 wf1Var, Activity activity) {
        super(activity);
        int i;
        this.e = wf1Var;
        wf1Var.G = this;
        setPadding(ol.M(18.0f), ol.M(10.0f), ol.M(18.0f), ol.M(17.0f));
        setClipChildren(false);
        na6 na6Var = new na6(activity, null);
        this.a = na6Var;
        na6Var.setTextSize(1, 15.0f);
        int i2 = xtb.F6;
        vub.X(na6Var, i2, null);
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        na6Var.setGravity(i);
        int i3 = xtb.J6;
        vub.G(na6Var, i3, null);
        int i4 = xtb.K6;
        vub.C(na6Var, i4, null);
        na6Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        uf1 uf1Var = new uf1((byte) 0, activity, this);
        wf1Var.H = uf1Var;
        this.b = uf1Var;
        uf1Var.setTextSize(1, 15.0f);
        vub.X(uf1Var, i2, null);
        uf1Var.setGravity(pf6.a0 ? 5 : 3);
        vub.G(uf1Var, i3, null);
        vub.C(uf1Var, i4, null);
        uf1Var.setPadding(ol.M(3.0f), 0, ol.M(3.0f), 0);
        addView(na6Var, tye.e(-1, -2, 48));
        addView(uf1Var, tye.e(-1, -2, 48));
        if (wf1Var.y != 0) {
            String M0 = pf6.M0(2131752911, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new gec("https://fragment.com", (psb) null), indexOf, lastIndexOf - 1, 33);
            }
            na6Var.setText(spannableStringBuilder);
            return;
        }
        na6Var.setText(ol.T2(pf6.M0(2131743301, null)));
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
        int M = ol.M(27.0f);
        na6 na6Var = this.a;
        int height = na6Var.getHeight() + M;
        if (uf1Var.getVisibility() == 0 && !TextUtils.isEmpty(uf1Var.getText())) {
            i = ol.M(8.0f) + uf1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = na6Var.getTranslationY();
        if (uf1Var.getVisibility() == 0 && !TextUtils.isEmpty(uf1Var.getText())) {
            f2 = ol.M(8.0f) + uf1Var.getMeasuredHeight();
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
                vf1Var.a.setTranslationY(ol.S1(translationY, f3, floatValue));
                vf1Var.c = Integer.valueOf(ol.V1(floatValue, i2, i3));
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
