package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class fya extends TimeAnimator {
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
                fya fyaVar = fya.this;
                int i2 = fyaVar.a;
                if (i2 > 0 && (i = fyaVar.b) > 0) {
                    int i3 = i2 - 1;
                    fyaVar.a = i3;
                    if (fyaVar.c != null) {
                        float[] fArr = fyaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = fyaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = fyaVar.e;
                            float f = fArr2[0];
                            fyaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            fyaVar.c.onAnimationUpdate(fyaVar);
                            return;
                        }
                        fyaVar.end();
                        return;
                    }
                    return;
                }
                fyaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / nm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
