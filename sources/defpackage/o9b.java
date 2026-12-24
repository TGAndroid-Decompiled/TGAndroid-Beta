package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class o9b extends TimeAnimator {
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
                o9b o9bVar = o9b.this;
                int i2 = o9bVar.a;
                if (i2 > 0 && (i = o9bVar.b) > 0) {
                    int i3 = i2 - 1;
                    o9bVar.a = i3;
                    if (o9bVar.c != null) {
                        float[] fArr = o9bVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = o9bVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = o9bVar.e;
                            float f = fArr2[0];
                            o9bVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            o9bVar.c.onAnimationUpdate(o9bVar);
                            return;
                        }
                        o9bVar.end();
                        return;
                    }
                    return;
                }
                o9bVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / cn.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
