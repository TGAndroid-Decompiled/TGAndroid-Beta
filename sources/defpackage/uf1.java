package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class uf1 extends FrameLayout {
    public static final int f = 0;
    public final n86 a;
    public final tf1 b;
    public Integer c;
    public ValueAnimator d;
    public final vf1 e;

    public uf1(vf1 vf1Var, Activity activity) {
        super(activity);
        int i;
        this.e = vf1Var;
        vf1Var.G = this;
        setPadding(hm.L(18.0f), hm.L(10.0f), hm.L(18.0f), hm.L(17.0f));
        setClipChildren(false);
        n86 n86Var = new n86(activity, null);
        this.a = n86Var;
        n86Var.setTextSize(1, 15.0f);
        int i2 = brb.F6;
        asb.X(n86Var, i2, null);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        n86Var.setGravity(i);
        int i3 = brb.J6;
        asb.G(n86Var, i3, null);
        int i4 = brb.K6;
        asb.C(n86Var, i4, null);
        n86Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        tf1 tf1Var = new tf1((byte) 0, activity, this);
        vf1Var.H = tf1Var;
        this.b = tf1Var;
        tf1Var.setTextSize(1, 15.0f);
        asb.X(tf1Var, i2, null);
        tf1Var.setGravity(nd6.a0 ? 5 : 3);
        asb.G(tf1Var, i3, null);
        asb.C(tf1Var, i4, null);
        tf1Var.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
        addView(n86Var, dve.e(-1, -2, 48));
        addView(tf1Var, dve.e(-1, -2, 48));
        if (vf1Var.y != 0) {
            String M0 = nd6.M0(2131752887, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new ibc("https://fragment.com", (spb) null), indexOf, lastIndexOf - 1, 33);
            }
            n86Var.setText(spannableStringBuilder);
            return;
        }
        n86Var.setText(hm.S2(nd6.M0(2131743283, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        tf1 tf1Var = this.b;
        if (tf1Var.getVisibility() == 0) {
            tf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int L = hm.L(27.0f);
        n86 n86Var = this.a;
        int height = n86Var.getHeight() + L;
        if (tf1Var.getVisibility() == 0 && !TextUtils.isEmpty(tf1Var.getText())) {
            i = hm.L(8.0f) + tf1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = n86Var.getTranslationY();
        if (tf1Var.getVisibility() == 0 && !TextUtils.isEmpty(tf1Var.getText())) {
            f2 = hm.L(8.0f) + tf1Var.getMeasuredHeight();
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
                uf1 uf1Var = uf1.this;
                uf1Var.a.setTranslationY(hm.R1(translationY, f3, floatValue));
                uf1Var.c = Integer.valueOf(hm.U1(floatValue, i2, i3));
                uf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(r53.h);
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
