package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class fg1 extends FrameLayout {
    public static final int f = 0;
    public final ic6 a;
    public final eg1 b;
    public Integer c;
    public ValueAnimator d;
    public final gg1 e;

    public fg1(gg1 gg1Var, Activity activity) {
        super(activity);
        int i;
        this.e = gg1Var;
        gg1Var.G = this;
        setPadding(bm.M(18.0f), bm.M(10.0f), bm.M(18.0f), bm.M(17.0f));
        setClipChildren(false);
        ic6 ic6Var = new ic6(activity, null);
        this.a = ic6Var;
        ic6Var.setTextSize(1, 15.0f);
        int i2 = nwb.F6;
        lxb.X(ic6Var, i2, null);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        ic6Var.setGravity(i);
        int i3 = nwb.J6;
        lxb.G(ic6Var, i3, null);
        int i4 = nwb.K6;
        lxb.C(ic6Var, i4, null);
        ic6Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        eg1 eg1Var = new eg1((byte) 0, activity, this);
        gg1Var.H = eg1Var;
        this.b = eg1Var;
        eg1Var.setTextSize(1, 15.0f);
        lxb.X(eg1Var, i2, null);
        eg1Var.setGravity(kh6.a0 ? 5 : 3);
        lxb.G(eg1Var, i3, null);
        lxb.C(eg1Var, i4, null);
        eg1Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
        addView(ic6Var, k1f.e(-1, -2, 48));
        addView(eg1Var, k1f.e(-1, -2, 48));
        if (gg1Var.y != 0) {
            String M0 = kh6.M0(2131752912, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new wgc("https://fragment.com", (fvb) null), indexOf, lastIndexOf - 1, 33);
            }
            ic6Var.setText(spannableStringBuilder);
            return;
        }
        ic6Var.setText(bm.V2(kh6.M0(2131743248, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        eg1 eg1Var = this.b;
        if (eg1Var.getVisibility() == 0) {
            eg1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        ic6 ic6Var = this.a;
        int height = ic6Var.getHeight() + M;
        if (eg1Var.getVisibility() == 0 && !TextUtils.isEmpty(eg1Var.getText())) {
            i = bm.M(8.0f) + eg1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = ic6Var.getTranslationY();
        if (eg1Var.getVisibility() == 0 && !TextUtils.isEmpty(eg1Var.getText())) {
            f2 = bm.M(8.0f) + eg1Var.getMeasuredHeight();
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
                fg1 fg1Var = fg1.this;
                fg1Var.a.setTranslationY(bm.U1(translationY, f3, floatValue));
                fg1Var.c = Integer.valueOf(bm.X1(floatValue, i2, i3));
                fg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(t63.h);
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
