package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class bg1 extends FrameLayout {
    public static final int f = 0;
    public final db6 a;
    public final ag1 b;
    public Integer c;
    public ValueAnimator d;
    public final cg1 e;

    public bg1(cg1 cg1Var, Activity activity) {
        super(activity);
        int i;
        this.e = cg1Var;
        cg1Var.G = this;
        setPadding(ul.M(18.0f), ul.M(10.0f), ul.M(18.0f), ul.M(17.0f));
        setClipChildren(false);
        db6 db6Var = new db6(activity, null);
        this.a = db6Var;
        db6Var.setTextSize(1, 15.0f);
        int i2 = svb.F6;
        qwb.X(db6Var, i2, null);
        if (fg6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        db6Var.setGravity(i);
        int i3 = svb.J6;
        qwb.G(db6Var, i3, null);
        int i4 = svb.K6;
        qwb.C(db6Var, i4, null);
        db6Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        ag1 ag1Var = new ag1((byte) 0, activity, this);
        cg1Var.H = ag1Var;
        this.b = ag1Var;
        ag1Var.setTextSize(1, 15.0f);
        qwb.X(ag1Var, i2, null);
        ag1Var.setGravity(fg6.a0 ? 5 : 3);
        qwb.G(ag1Var, i3, null);
        qwb.C(ag1Var, i4, null);
        ag1Var.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        addView(db6Var, n0f.e(-1, -2, 48));
        addView(ag1Var, n0f.e(-1, -2, 48));
        if (cg1Var.y != 0) {
            String M0 = fg6.M0(2131752912, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new cgc("https://fragment.com", (jub) null), indexOf, lastIndexOf - 1, 33);
            }
            db6Var.setText(spannableStringBuilder);
            return;
        }
        db6Var.setText(ul.U2(fg6.M0(2131743257, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        ag1 ag1Var = this.b;
        if (ag1Var.getVisibility() == 0) {
            ag1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = ul.M(27.0f);
        db6 db6Var = this.a;
        int height = db6Var.getHeight() + M;
        if (ag1Var.getVisibility() == 0 && !TextUtils.isEmpty(ag1Var.getText())) {
            i = ul.M(8.0f) + ag1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = db6Var.getTranslationY();
        if (ag1Var.getVisibility() == 0 && !TextUtils.isEmpty(ag1Var.getText())) {
            f2 = ul.M(8.0f) + ag1Var.getMeasuredHeight();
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
                bg1 bg1Var = bg1.this;
                bg1Var.a.setTranslationY(ul.T1(translationY, f3, floatValue));
                bg1Var.c = Integer.valueOf(ul.W1(floatValue, i2, i3));
                bg1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(n63.h);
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
