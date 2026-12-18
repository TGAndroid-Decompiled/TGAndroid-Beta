package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class r7b extends TimeAnimator {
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
                r7b r7bVar = r7b.this;
                int i2 = r7bVar.a;
                if (i2 > 0 && (i = r7bVar.b) > 0) {
                    int i3 = i2 - 1;
                    r7bVar.a = i3;
                    if (r7bVar.c != null) {
                        float[] fArr = r7bVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = r7bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = r7bVar.e;
                            float f = fArr2[0];
                            r7bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            r7bVar.c.onAnimationUpdate(r7bVar);
                            return;
                        }
                        r7bVar.end();
                        return;
                    }
                    return;
                }
                r7bVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / cm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
