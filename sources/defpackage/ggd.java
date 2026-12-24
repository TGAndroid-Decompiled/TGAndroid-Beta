package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class ggd implements ValueAnimator.AnimatorUpdateListener {
    public final mgd a;
    public final bhd b;
    public final bhd c;
    public final int d;
    public final View e;

    public ggd(mgd mgdVar, bhd bhdVar, bhd bhdVar2, int i, View view) {
        this.a = mgdVar;
        this.b = bhdVar;
        this.c = bhdVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        rgd ngdVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        mgd mgdVar = this.a;
        lgd lgdVar = mgdVar.a;
        lgdVar.d(animatedFraction);
        float b = lgdVar.b();
        PathInterpolator pathInterpolator = igd.e;
        int i = Build.VERSION.SDK_INT;
        bhd bhdVar = this.b;
        if (i >= 34) {
            ngdVar = new qgd(bhdVar);
        } else if (i >= 30) {
            ngdVar = new pgd(bhdVar);
        } else if (i >= 29) {
            ngdVar = new ogd(bhdVar);
        } else {
            ngdVar = new ngd(bhdVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            ygd ygdVar = bhdVar.a;
            if (i3 == 0) {
                ngdVar.c(i2, ygdVar.f(i2));
            } else {
                hx5 f = ygdVar.f(i2);
                hx5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                ngdVar.c(i2, bhd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        igd.g(this.e, ngdVar.b(), Collections.singletonList(mgdVar));
    }
}
