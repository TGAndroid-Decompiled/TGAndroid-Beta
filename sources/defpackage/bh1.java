package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class bh1 extends FrameLayout {
    public static final int f = 0;
    public final mi6 a;
    public final ah1 b;
    public Integer c;
    public ValueAnimator d;
    public final ch1 e;

    public bh1(ch1 ch1Var, Activity activity) {
        super(activity);
        int i;
        this.e = ch1Var;
        ch1Var.J = this;
        setPadding(cm.M(18.0f), cm.M(10.0f), cm.M(18.0f), cm.M(17.0f));
        setClipChildren(false);
        mi6 mi6Var = new mi6(activity, null);
        this.a = mi6Var;
        mi6Var.setTextSize(1, 15.0f);
        int i2 = j6c.z6;
        m7c.X(mi6Var, i2, null);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        mi6Var.setGravity(i);
        int i3 = j6c.D6;
        m7c.G(mi6Var, i3, null);
        int i4 = j6c.E6;
        m7c.C(mi6Var, i4, null);
        mi6Var.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
        ah1 ah1Var = new ah1((byte) 0, activity, this);
        ch1Var.K = ah1Var;
        this.b = ah1Var;
        ah1Var.setTextSize(1, 15.0f);
        m7c.X(ah1Var, i2, null);
        ah1Var.setGravity(on6.a0 ? 5 : 3);
        m7c.G(ah1Var, i3, null);
        m7c.C(ah1Var, i4, null);
        ah1Var.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
        addView(mi6Var, zdf.e(-1, -2, 48));
        addView(ah1Var, zdf.e(-1, -2, 48));
        if (ch1Var.y != 0) {
            String M0 = on6.M0(2131752913, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new drc("https://fragment.com", (a5c) null), indexOf, lastIndexOf - 1, 33);
            }
            mi6Var.setText(spannableStringBuilder);
            return;
        }
        mi6Var.setText(cm.V2(on6.M0(2131743182, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        ah1 ah1Var = this.b;
        if (ah1Var.getVisibility() == 0) {
            ah1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = cm.M(27.0f);
        mi6 mi6Var = this.a;
        int height = mi6Var.getHeight() + M;
        if (ah1Var.getVisibility() == 0 && !TextUtils.isEmpty(ah1Var.getText())) {
            i = cm.M(8.0f) + ah1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = mi6Var.getTranslationY();
        if (ah1Var.getVisibility() == 0 && !TextUtils.isEmpty(ah1Var.getText())) {
            f2 = cm.M(8.0f) + ah1Var.getMeasuredHeight();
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
                bh1 bh1Var = bh1.this;
                bh1Var.a.setTranslationY(cm.U1(translationY, f3, floatValue));
                bh1Var.c = Integer.valueOf(cm.X1(floatValue, i2, i3));
                bh1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(i83.h);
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
