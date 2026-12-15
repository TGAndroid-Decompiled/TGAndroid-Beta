package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class hg1 extends FrameLayout {
    public static final int f = 0;
    public final dd6 a;
    public final gg1 b;
    public Integer c;
    public ValueAnimator d;
    public final ig1 e;

    public hg1(ig1 ig1Var, Activity activity) {
        super(activity);
        int i;
        this.e = ig1Var;
        ig1Var.G = this;
        setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(17.0f));
        setClipChildren(false);
        dd6 dd6Var = new dd6(activity, null);
        this.a = dd6Var;
        dd6Var.setTextSize(1, 15.0f);
        int i2 = vxb.z6;
        xyb.X(dd6Var, i2, null);
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        dd6Var.setGravity(i);
        int i3 = vxb.D6;
        xyb.G(dd6Var, i3, null);
        int i4 = vxb.E6;
        xyb.C(dd6Var, i4, null);
        dd6Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        gg1 gg1Var = new gg1((byte) 0, activity, this);
        ig1Var.H = gg1Var;
        this.b = gg1Var;
        gg1Var.setTextSize(1, 15.0f);
        xyb.X(gg1Var, i2, null);
        gg1Var.setGravity(fi6.a0 ? 5 : 3);
        xyb.G(gg1Var, i3, null);
        xyb.C(gg1Var, i4, null);
        gg1Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(dd6Var, x2f.e(-1, -2, 48));
        addView(gg1Var, x2f.e(-1, -2, 48));
        if (ig1Var.y != 0) {
            String M0 = fi6.M0(2131752913, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new dic("https://fragment.com", (owb) null), indexOf, lastIndexOf - 1, 33);
            }
            dd6Var.setText(spannableStringBuilder);
            return;
        }
        dd6Var.setText(bm.V2(fi6.M0(2131743218, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        gg1 gg1Var = this.b;
        if (gg1Var.getVisibility() == 0) {
            gg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = bm.M(27.0f);
        dd6 dd6Var = this.a;
        int height = dd6Var.getHeight() + M;
        if (gg1Var.getVisibility() == 0 && !TextUtils.isEmpty(gg1Var.getText())) {
            i = bm.M(8.0f) + gg1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = dd6Var.getTranslationY();
        if (gg1Var.getVisibility() == 0 && !TextUtils.isEmpty(gg1Var.getText())) {
            f2 = bm.M(8.0f) + gg1Var.getMeasuredHeight();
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
                hg1 hg1Var = hg1.this;
                hg1Var.a.setTranslationY(bm.U1(translationY, f3, floatValue));
                hg1Var.c = Integer.valueOf(bm.X1(floatValue, i2, i3));
                hg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(f73.h);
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
