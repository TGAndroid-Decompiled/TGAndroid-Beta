package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class i8d implements ValueAnimator.AnimatorUpdateListener {
    public final o8d a;
    public final d9d b;
    public final d9d c;
    public final int d;
    public final View e;

    public i8d(o8d o8dVar, d9d d9dVar, d9d d9dVar2, int i, View view) {
        this.a = o8dVar;
        this.b = d9dVar;
        this.c = d9dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t8d p8dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        o8d o8dVar = this.a;
        n8d n8dVar = o8dVar.a;
        n8dVar.d(animatedFraction);
        float b = n8dVar.b();
        PathInterpolator pathInterpolator = k8d.e;
        int i = Build.VERSION.SDK_INT;
        d9d d9dVar = this.b;
        if (i >= 34) {
            p8dVar = new s8d(d9dVar);
        } else if (i >= 30) {
            p8dVar = new r8d(d9dVar);
        } else if (i >= 29) {
            p8dVar = new q8d(d9dVar);
        } else {
            p8dVar = new p8d(d9dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            a9d a9dVar = d9dVar.a;
            if (i3 == 0) {
                p8dVar.c(i2, a9dVar.f(i2));
            } else {
                gu5 f = a9dVar.f(i2);
                gu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                p8dVar.c(i2, d9d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        k8d.g(this.e, p8dVar.b(), Collections.singletonList(o8dVar));
    }
}
