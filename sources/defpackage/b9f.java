package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class b9f implements ValueAnimator.AnimatorUpdateListener {
    public final h9f a;
    public final w9f b;
    public final w9f c;
    public final int d;
    public final View e;

    public b9f(h9f h9fVar, w9f w9fVar, w9f w9fVar2, int i, View view) {
        this.a = h9fVar;
        this.b = w9fVar;
        this.c = w9fVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        m9f i9fVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        h9f h9fVar = this.a;
        g9f g9fVar = h9fVar.a;
        g9fVar.d(animatedFraction);
        float b = g9fVar.b();
        PathInterpolator pathInterpolator = d9f.e;
        int i = Build.VERSION.SDK_INT;
        w9f w9fVar = this.b;
        if (i >= 34) {
            i9fVar = new l9f(w9fVar);
        } else if (i >= 30) {
            i9fVar = new k9f(w9fVar);
        } else if (i >= 29) {
            i9fVar = new j9f(w9fVar);
        } else {
            i9fVar = new i9f(w9fVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            t9f t9fVar = w9fVar.a;
            if (i3 == 0) {
                i9fVar.c(i2, t9fVar.f(i2));
            } else {
                t26 f = t9fVar.f(i2);
                t26 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                i9fVar.c(i2, w9f.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        d9f.g(this.e, i9fVar.b(), Collections.singletonList(h9fVar));
    }
}
