package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class j7d implements ValueAnimator.AnimatorUpdateListener {
    public final p7d a;
    public final e8d b;
    public final e8d c;
    public final int d;
    public final View e;

    public j7d(p7d p7dVar, e8d e8dVar, e8d e8dVar2, int i, View view) {
        this.a = p7dVar;
        this.b = e8dVar;
        this.c = e8dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        u7d q7dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        p7d p7dVar = this.a;
        o7d o7dVar = p7dVar.a;
        o7dVar.d(animatedFraction);
        float b = o7dVar.b();
        PathInterpolator pathInterpolator = l7d.e;
        int i = Build.VERSION.SDK_INT;
        e8d e8dVar = this.b;
        if (i >= 34) {
            q7dVar = new t7d(e8dVar);
        } else if (i >= 30) {
            q7dVar = new s7d(e8dVar);
        } else if (i >= 29) {
            q7dVar = new r7d(e8dVar);
        } else {
            q7dVar = new q7d(e8dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            b8d b8dVar = e8dVar.a;
            if (i3 == 0) {
                q7dVar.c(i2, b8dVar.f(i2));
            } else {
                lt5 f = b8dVar.f(i2);
                lt5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                q7dVar.c(i2, e8d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        l7d.g(this.e, q7dVar.b(), Collections.singletonList(p7dVar));
    }
}
