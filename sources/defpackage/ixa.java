package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class ixa extends TimeAnimator {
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
                ixa ixaVar = ixa.this;
                int i2 = ixaVar.a;
                if (i2 > 0 && (i = ixaVar.b) > 0) {
                    int i3 = i2 - 1;
                    ixaVar.a = i3;
                    if (ixaVar.c != null) {
                        float[] fArr = ixaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = ixaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = ixaVar.e;
                            float f = fArr2[0];
                            ixaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            ixaVar.c.onAnimationUpdate(ixaVar);
                            return;
                        }
                        ixaVar.end();
                        return;
                    }
                    return;
                }
                ixaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / pl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
