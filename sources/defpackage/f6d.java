package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class f6d implements ValueAnimator.AnimatorUpdateListener {
    public final l6d a;
    public final a7d b;
    public final a7d c;
    public final int d;
    public final View e;

    public f6d(l6d l6dVar, a7d a7dVar, a7d a7dVar2, int i, View view) {
        this.a = l6dVar;
        this.b = a7dVar;
        this.c = a7dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        q6d m6dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        l6d l6dVar = this.a;
        k6d k6dVar = l6dVar.a;
        k6dVar.d(animatedFraction);
        float b = k6dVar.b();
        PathInterpolator pathInterpolator = h6d.e;
        int i = Build.VERSION.SDK_INT;
        a7d a7dVar = this.b;
        if (i >= 34) {
            m6dVar = new p6d(a7dVar);
        } else if (i >= 30) {
            m6dVar = new o6d(a7dVar);
        } else if (i >= 29) {
            m6dVar = new n6d(a7dVar);
        } else {
            m6dVar = new m6d(a7dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            x6d x6dVar = a7dVar.a;
            if (i3 == 0) {
                m6dVar.c(i2, x6dVar.f(i2));
            } else {
                os5 f = x6dVar.f(i2);
                os5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                m6dVar.c(i2, a7d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        h6d.g(this.e, m6dVar.b(), Collections.singletonList(l6dVar));
    }
}
