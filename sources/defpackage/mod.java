package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class mod implements ValueAnimator.AnimatorUpdateListener {
    public final tod a;
    public final ipd b;
    public final ipd c;
    public final int d;
    public final View e;

    public mod(tod todVar, ipd ipdVar, ipd ipdVar2, int i, View view) {
        this.a = todVar;
        this.b = ipdVar;
        this.c = ipdVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        yod uodVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        tod todVar = this.a;
        sod sodVar = todVar.a;
        sodVar.d(animatedFraction);
        float b = sodVar.b();
        PathInterpolator pathInterpolator = ood.e;
        int i = Build.VERSION.SDK_INT;
        ipd ipdVar = this.b;
        if (i >= 34) {
            uodVar = new xod(ipdVar);
        } else if (i >= 30) {
            uodVar = new wod(ipdVar);
        } else if (i >= 29) {
            uodVar = new vod(ipdVar);
        } else {
            uodVar = new uod(ipdVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            fpd fpdVar = ipdVar.a;
            if (i3 == 0) {
                uodVar.c(i2, fpdVar.f(i2));
            } else {
                x26 f = fpdVar.f(i2);
                x26 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                uodVar.c(i2, ipd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ood.g(this.e, uodVar.b(), Collections.singletonList(todVar));
    }
}
