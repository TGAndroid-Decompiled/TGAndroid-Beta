package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class uza extends TimeAnimator {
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
                uza uzaVar = uza.this;
                int i2 = uzaVar.a;
                if (i2 > 0 && (i = uzaVar.b) > 0) {
                    int i3 = i2 - 1;
                    uzaVar.a = i3;
                    if (uzaVar.c != null) {
                        float[] fArr = uzaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = uzaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = uzaVar.e;
                            float f = fArr2[0];
                            uzaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            uzaVar.c.onAnimationUpdate(uzaVar);
                            return;
                        }
                        uzaVar.end();
                        return;
                    }
                    return;
                }
                uzaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
