package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class if1 extends FrameLayout {
    public static final int f = 0;
    public final t96 a;
    public final hf1 b;
    public Integer c;
    public ValueAnimator d;
    public final jf1 e;

    public if1(jf1 jf1Var, Activity activity) {
        super(activity);
        int i;
        this.e = jf1Var;
        jf1Var.G = this;
        setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(17.0f));
        setClipChildren(false);
        t96 t96Var = new t96(activity, null);
        this.a = t96Var;
        t96Var.setTextSize(1, 15.0f);
        int i2 = etb.F6;
        cub.X(t96Var, i2, null);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        t96Var.setGravity(i);
        int i3 = etb.J6;
        cub.G(t96Var, i3, null);
        int i4 = etb.K6;
        cub.C(t96Var, i4, null);
        t96Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        hf1 hf1Var = new hf1((byte) 0, activity, this);
        jf1Var.H = hf1Var;
        this.b = hf1Var;
        hf1Var.setTextSize(1, 15.0f);
        cub.X(hf1Var, i2, null);
        hf1Var.setGravity(ue6.a0 ? 5 : 3);
        cub.G(hf1Var, i3, null);
        cub.C(hf1Var, i4, null);
        hf1Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(t96Var, vxe.e(-1, -2, 48));
        addView(hf1Var, vxe.e(-1, -2, 48));
        if (jf1Var.y != 0) {
            String M0 = ue6.M0(2131752911, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new ldc("https://fragment.com", (wrb) null), indexOf, lastIndexOf - 1, 33);
            }
            t96Var.setText(spannableStringBuilder);
            return;
        }
        t96Var.setText(gl.T2(ue6.M0(2131743302, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        hf1 hf1Var = this.b;
        if (hf1Var.getVisibility() == 0) {
            hf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = gl.M(27.0f);
        t96 t96Var = this.a;
        int height = t96Var.getHeight() + M;
        if (hf1Var.getVisibility() == 0 && !TextUtils.isEmpty(hf1Var.getText())) {
            i = gl.M(8.0f) + hf1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = t96Var.getTranslationY();
        if (hf1Var.getVisibility() == 0 && !TextUtils.isEmpty(hf1Var.getText())) {
            f2 = gl.M(8.0f) + hf1Var.getMeasuredHeight();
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
                if1 if1Var = if1.this;
                if1Var.a.setTranslationY(gl.S1(translationY, f3, floatValue));
                if1Var.c = Integer.valueOf(gl.V1(floatValue, i2, i3));
                if1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(q53.h);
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
