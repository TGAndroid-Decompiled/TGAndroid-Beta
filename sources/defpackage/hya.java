package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class hya extends TimeAnimator {
    public int a;
    public int b;
    public ValueAnimator.AnimatorUpdateListener c;
    public Float d;
    public float[] e;

    @Override
    public final void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.c = animatorUpdateListener;
    }

    @Override
    public final void end() {
        this.c = null;
        super.end();
    }

    @Override
    public final Object getAnimatedValue() {
        return this.d;
    }

    @Override
    public final void setFloatValues(float[] fArr) {
        super.setFloatValues(fArr);
        this.e = fArr;
    }

    @Override
    public final void start() {
        setTimeListener(new TimeAnimator.TimeListener() {
            @Override
            public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
                int i;
                hya hyaVar = hya.this;
                int i2 = hyaVar.a;
                if (i2 > 0 && (i = hyaVar.b) > 0) {
                    int i3 = i2 - 1;
                    hyaVar.a = i3;
                    if (hyaVar.c != null) {
                        float[] fArr = hyaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = hyaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = hyaVar.e;
                            float f = fArr2[0];
                            hyaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            hyaVar.c.onAnimationUpdate(hyaVar);
                            return;
                        }
                        hyaVar.end();
                        return;
                    }
                    return;
                }
                hyaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / am.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
