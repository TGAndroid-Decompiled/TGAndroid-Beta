package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class th1 extends FrameLayout {
    public static final int f = 0;
    public final pj6 a;
    public final sh1 b;
    public Integer c;
    public ValueAnimator d;
    public final uh1 e;

    public th1(uh1 uh1Var, Activity activity) {
        super(activity);
        int i;
        this.e = uh1Var;
        uh1Var.J = this;
        setPadding(an.M(18.0f), an.M(10.0f), an.M(18.0f), an.M(17.0f));
        setClipChildren(false);
        pj6 pj6Var = new pj6(activity, null);
        this.a = pj6Var;
        pj6Var.setTextSize(1, 15.0f);
        int i2 = ord.z6;
        qsd.X(pj6Var, i2, null);
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        pj6Var.setGravity(i);
        int i3 = ord.D6;
        qsd.G(pj6Var, i3, null);
        int i4 = ord.E6;
        qsd.C(pj6Var, i4, null);
        pj6Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        sh1 sh1Var = new sh1((byte) 0, activity, this);
        uh1Var.K = sh1Var;
        this.b = sh1Var;
        sh1Var.setTextSize(1, 15.0f);
        qsd.X(sh1Var, i2, null);
        sh1Var.setGravity(qo6.a0 ? 5 : 3);
        qsd.G(sh1Var, i3, null);
        qsd.C(sh1Var, i4, null);
        sh1Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        addView(pj6Var, tzg.e(-1, -2, 48));
        addView(sh1Var, tzg.e(-1, -2, 48));
        if (uh1Var.y != 0) {
            String M0 = qo6.M0(2131752881, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new pce("https://fragment.com", (gqd) null), indexOf, lastIndexOf - 1, 33);
            }
            pj6Var.setText(spannableStringBuilder);
            return;
        }
        pj6Var.setText(an.X2(qo6.M0(2131743109, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        sh1 sh1Var = this.b;
        if (sh1Var.getVisibility() == 0) {
            sh1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = an.M(27.0f);
        pj6 pj6Var = this.a;
        int height = pj6Var.getHeight() + M;
        if (sh1Var.getVisibility() == 0 && !TextUtils.isEmpty(sh1Var.getText())) {
            i = an.M(8.0f) + sh1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = pj6Var.getTranslationY();
        if (sh1Var.getVisibility() == 0 && !TextUtils.isEmpty(sh1Var.getText())) {
            f2 = an.M(8.0f) + sh1Var.getMeasuredHeight();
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
                th1 th1Var = th1.this;
                th1Var.a.setTranslationY(an.V1(translationY, f3, floatValue));
                th1Var.c = Integer.valueOf(an.Y1(floatValue, i2, i3));
                th1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(d93.h);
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
