package defpackage;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
public final class bva extends TimeAnimator {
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
                bva bvaVar = bva.this;
                int i2 = bvaVar.a;
                if (i2 > 0 && (i = bvaVar.b) > 0) {
                    int i3 = i2 - 1;
                    bvaVar.a = i3;
                    if (bvaVar.c != null) {
                        float[] fArr = bvaVar.e;
                        if (fArr != null && fArr.length == 2) {
                            float interpolation = bvaVar.getInterpolator().getInterpolation(1.0f - (i3 / i));
                            float[] fArr2 = bvaVar.e;
                            float f = fArr2[0];
                            bvaVar.d = Float.valueOf(((fArr2[1] - f) * interpolation) + f);
                            bvaVar.c.onAnimationUpdate(bvaVar);
                            return;
                        }
                        bvaVar.end();
                        return;
                    }
                    return;
                }
                bvaVar.end();
            }
        });
        int duration = (int) (((float) getDuration()) / gl.t);
        this.a = duration;
        this.b = duration;
        super.start();
    }
}
