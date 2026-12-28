package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class lg1 extends FrameLayout {
    public static final int f = 0;
    public final kd6 a;
    public final kg1 b;
    public Integer c;
    public ValueAnimator d;
    public final mg1 e;

    public lg1(mg1 mg1Var, Activity activity) {
        super(activity);
        int i;
        this.e = mg1Var;
        mg1Var.J = this;
        setPadding(nm.M(18.0f), nm.M(10.0f), nm.M(18.0f), nm.M(17.0f));
        setClipChildren(false);
        kd6 kd6Var = new kd6(activity, null);
        this.a = kd6Var;
        kd6Var.setTextSize(1, 15.0f);
        int i2 = aje.z6;
        cke.X(kd6Var, i2, null);
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        kd6Var.setGravity(i);
        int i3 = aje.D6;
        cke.G(kd6Var, i3, null);
        int i4 = aje.E6;
        cke.C(kd6Var, i4, null);
        kd6Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        kg1 kg1Var = new kg1((byte) 0, activity, this);
        mg1Var.K = kg1Var;
        this.b = kg1Var;
        kg1Var.setTextSize(1, 15.0f);
        cke.X(kg1Var, i2, null);
        kg1Var.setGravity(ki6.a0 ? 5 : 3);
        cke.G(kg1Var, i3, null);
        cke.C(kg1Var, i4, null);
        kg1Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
        addView(kd6Var, nqh.e(-1, -2, 48));
        addView(kg1Var, nqh.e(-1, -2, 48));
        if (mg1Var.y != 0) {
            String M0 = ki6.M0(2131752881, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new h3f("https://fragment.com", (she) null), indexOf, lastIndexOf - 1, 33);
            }
            kd6Var.setText(spannableStringBuilder);
            return;
        }
        kd6Var.setText(nm.X2(ki6.M0(2131743109, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        kg1 kg1Var = this.b;
        if (kg1Var.getVisibility() == 0) {
            kg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        kd6 kd6Var = this.a;
        int height = kd6Var.getHeight() + M;
        if (kg1Var.getVisibility() == 0 && !TextUtils.isEmpty(kg1Var.getText())) {
            i = nm.M(8.0f) + kg1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = kd6Var.getTranslationY();
        if (kg1Var.getVisibility() == 0 && !TextUtils.isEmpty(kg1Var.getText())) {
            f2 = nm.M(8.0f) + kg1Var.getMeasuredHeight();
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
                lg1 lg1Var = lg1.this;
                lg1Var.a.setTranslationY(nm.V1(translationY, f3, floatValue));
                lg1Var.c = Integer.valueOf(nm.Y1(floatValue, i2, i3));
                lg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(h63.h);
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
