package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class mg1 extends FrameLayout {
    public static final int f = 0;
    public final od6 a;
    public final lg1 b;
    public Integer c;
    public ValueAnimator d;
    public final ng1 e;

    public mg1(ng1 ng1Var, Activity activity) {
        super(activity);
        int i;
        this.e = ng1Var;
        ng1Var.J = this;
        setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(17.0f));
        setClipChildren(false);
        od6 od6Var = new od6(activity, null);
        this.a = od6Var;
        od6Var.setTextSize(1, 15.0f);
        int i2 = yle.z6;
        ane.X(od6Var, i2, null);
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        od6Var.setGravity(i);
        int i3 = yle.D6;
        ane.G(od6Var, i3, null);
        int i4 = yle.E6;
        ane.C(od6Var, i4, null);
        od6Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        lg1 lg1Var = new lg1((byte) 0, activity, this);
        ng1Var.K = lg1Var;
        this.b = lg1Var;
        lg1Var.setTextSize(1, 15.0f);
        ane.X(lg1Var, i2, null);
        lg1Var.setGravity(fj6.a0 ? 5 : 3);
        ane.G(lg1Var, i3, null);
        ane.C(lg1Var, i4, null);
        lg1Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        addView(od6Var, euh.e(-1, -2, 48));
        addView(lg1Var, euh.e(-1, -2, 48));
        if (ng1Var.y != 0) {
            String M0 = fj6.M0(2131752881, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new z6f("https://fragment.com", (oke) null), indexOf, lastIndexOf - 1, 33);
            }
            od6Var.setText(spannableStringBuilder);
            return;
        }
        od6Var.setText(nm.X2(fj6.M0(2131743075, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        lg1 lg1Var = this.b;
        if (lg1Var.getVisibility() == 0) {
            lg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = nm.M(27.0f);
        od6 od6Var = this.a;
        int height = od6Var.getHeight() + M;
        if (lg1Var.getVisibility() == 0 && !TextUtils.isEmpty(lg1Var.getText())) {
            i = nm.M(8.0f) + lg1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = od6Var.getTranslationY();
        if (lg1Var.getVisibility() == 0 && !TextUtils.isEmpty(lg1Var.getText())) {
            f2 = nm.M(8.0f) + lg1Var.getMeasuredHeight();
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
                mg1 mg1Var = mg1.this;
                mg1Var.a.setTranslationY(nm.V1(translationY, f3, floatValue));
                mg1Var.c = Integer.valueOf(nm.Y1(floatValue, i2, i3));
                mg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(i63.h);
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
