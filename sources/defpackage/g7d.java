package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class g7d implements ValueAnimator.AnimatorUpdateListener {
    public final m7d a;
    public final b8d b;
    public final b8d c;
    public final int d;
    public final View e;

    public g7d(m7d m7dVar, b8d b8dVar, b8d b8dVar2, int i, View view) {
        this.a = m7dVar;
        this.b = b8dVar;
        this.c = b8dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        r7d n7dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        m7d m7dVar = this.a;
        l7d l7dVar = m7dVar.a;
        l7dVar.d(animatedFraction);
        float b = l7dVar.b();
        PathInterpolator pathInterpolator = i7d.e;
        int i = Build.VERSION.SDK_INT;
        b8d b8dVar = this.b;
        if (i >= 34) {
            n7dVar = new q7d(b8dVar);
        } else if (i >= 30) {
            n7dVar = new p7d(b8dVar);
        } else if (i >= 29) {
            n7dVar = new o7d(b8dVar);
        } else {
            n7dVar = new n7d(b8dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            y7d y7dVar = b8dVar.a;
            if (i3 == 0) {
                n7dVar.c(i2, y7dVar.f(i2));
            } else {
                kt5 f = y7dVar.f(i2);
                kt5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                n7dVar.c(i2, b8d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        i7d.g(this.e, n7dVar.b(), Collections.singletonList(m7dVar));
    }
}
