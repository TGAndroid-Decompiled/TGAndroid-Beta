package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class ucd implements ValueAnimator.AnimatorUpdateListener {
    public final add a;
    public final pdd b;
    public final pdd c;
    public final int d;
    public final View e;

    public ucd(add addVar, pdd pddVar, pdd pddVar2, int i, View view) {
        this.a = addVar;
        this.b = pddVar;
        this.c = pddVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        fdd bddVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        add addVar = this.a;
        zcd zcdVar = addVar.a;
        zcdVar.d(animatedFraction);
        float b = zcdVar.b();
        PathInterpolator pathInterpolator = wcd.e;
        int i = Build.VERSION.SDK_INT;
        pdd pddVar = this.b;
        if (i >= 34) {
            bddVar = new edd(pddVar);
        } else if (i >= 30) {
            bddVar = new ddd(pddVar);
        } else if (i >= 29) {
            bddVar = new cdd(pddVar);
        } else {
            bddVar = new bdd(pddVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            mdd mddVar = pddVar.a;
            if (i3 == 0) {
                bddVar.c(i2, mddVar.f(i2));
            } else {
                vw5 f = mddVar.f(i2);
                vw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                bddVar.c(i2, pdd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        wcd.g(this.e, bddVar.b(), Collections.singletonList(addVar));
    }
}
