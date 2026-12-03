package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class uva extends TimeAnimator {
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
                uva uvaVar = uva.this;
                int i2 = uvaVar.a;
                if (i2 > 0 && (i = uvaVar.b) > 0) {
                    int i3 = i2 - 1;
                    uvaVar.a = i3;
                    if (uvaVar.c != null) {
                        float[] fArr = uvaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = uvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = uvaVar.e;
                            float f = fArr2[0];
                            uvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            uvaVar.c.onAnimationUpdate(uvaVar);
                            return;
                        }
                        uvaVar.end();
                        return;
                    }
                    return;
                }
                uvaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / ol.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
