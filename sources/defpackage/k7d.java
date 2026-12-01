package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class k7d implements ValueAnimator.AnimatorUpdateListener {
    public final q7d a;
    public final f8d b;
    public final f8d c;
    public final int d;
    public final View e;

    public k7d(q7d q7dVar, f8d f8dVar, f8d f8dVar2, int i, View view) {
        this.a = q7dVar;
        this.b = f8dVar;
        this.c = f8dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        v7d r7dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        q7d q7dVar = this.a;
        p7d p7dVar = q7dVar.a;
        p7dVar.d(animatedFraction);
        float b = p7dVar.b();
        PathInterpolator pathInterpolator = m7d.e;
        int i = Build.VERSION.SDK_INT;
        f8d f8dVar = this.b;
        if (i >= 34) {
            r7dVar = new u7d(f8dVar);
        } else if (i >= 30) {
            r7dVar = new t7d(f8dVar);
        } else if (i >= 29) {
            r7dVar = new s7d(f8dVar);
        } else {
            r7dVar = new r7d(f8dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            c8d c8dVar = f8dVar.a;
            if (i3 == 0) {
                r7dVar.c(i2, c8dVar.f(i2));
            } else {
                kt5 f = c8dVar.f(i2);
                kt5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                r7dVar.c(i2, f8d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        m7d.g(this.e, r7dVar.b(), Collections.singletonList(q7dVar));
    }
}
