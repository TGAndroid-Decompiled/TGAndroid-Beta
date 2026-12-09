package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class nya extends TimeAnimator {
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
                nya nyaVar = nya.this;
                int i2 = nyaVar.a;
                if (i2 > 0 && (i = nyaVar.b) > 0) {
                    int i3 = i2 - 1;
                    nyaVar.a = i3;
                    if (nyaVar.c != null) {
                        float[] fArr = nyaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = nyaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = nyaVar.e;
                            float f = fArr2[0];
                            nyaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            nyaVar.c.onAnimationUpdate(nyaVar);
                            return;
                        }
                        nyaVar.end();
                        return;
                    }
                    return;
                }
                nyaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / bm.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
