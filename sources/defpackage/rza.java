package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class rza extends TimeAnimator {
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
                rza rzaVar = rza.this;
                int i2 = rzaVar.a;
                if (i2 > 0 && (i = rzaVar.b) > 0) {
                    int i3 = i2 - 1;
                    rzaVar.a = i3;
                    if (rzaVar.c != null) {
                        float[] fArr = rzaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = rzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = rzaVar.e;
                            float f = fArr2[0];
                            rzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            rzaVar.c.onAnimationUpdate(rzaVar);
                            return;
                        }
                        rzaVar.end();
                        return;
                    }
                    return;
                }
                rzaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
