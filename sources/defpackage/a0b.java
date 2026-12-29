package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class a0b extends TimeAnimator {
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
                a0b a0bVar = a0b.this;
                int i2 = a0bVar.a;
                if (i2 > 0 && (i = a0bVar.b) > 0) {
                    int i3 = i2 - 1;
                    a0bVar.a = i3;
                    if (a0bVar.c != null) {
                        float[] fArr = a0bVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = a0bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = a0bVar.e;
                            float f = fArr2[0];
                            a0bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            a0bVar.c.onAnimationUpdate(a0bVar);
                            return;
                        }
                        a0bVar.end();
                        return;
                    }
                    return;
                }
                a0bVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / nm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
