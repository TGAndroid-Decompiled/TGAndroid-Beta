package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class t1b extends TimeAnimator {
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
                t1b t1bVar = t1b.this;
                int i2 = t1bVar.a;
                if (i2 > 0 && (i = t1bVar.b) > 0) {
                    int i3 = i2 - 1;
                    t1bVar.a = i3;
                    if (t1bVar.c != null) {
                        float[] fArr = t1bVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = t1bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = t1bVar.e;
                            float f = fArr2[0];
                            t1bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            t1bVar.c.onAnimationUpdate(t1bVar);
                            return;
                        }
                        t1bVar.end();
                        return;
                    }
                    return;
                }
                t1bVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
