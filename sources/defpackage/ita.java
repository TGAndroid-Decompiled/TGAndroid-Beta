package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class ita extends TimeAnimator {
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
                ita itaVar = ita.this;
                int i2 = itaVar.a;
                if (i2 > 0 && (i = itaVar.b) > 0) {
                    int i3 = i2 - 1;
                    itaVar.a = i3;
                    if (itaVar.c != null) {
                        float[] fArr = itaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = itaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = itaVar.e;
                            float f = fArr2[0];
                            itaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            itaVar.c.onAnimationUpdate(itaVar);
                            return;
                        }
                        itaVar.end();
                        return;
                    }
                    return;
                }
                itaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / pm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
