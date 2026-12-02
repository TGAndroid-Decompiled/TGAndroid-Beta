package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class j8d implements ValueAnimator.AnimatorUpdateListener {
    public final p8d a;
    public final e9d b;
    public final e9d c;
    public final int d;
    public final View e;

    public j8d(p8d p8dVar, e9d e9dVar, e9d e9dVar2, int i, View view) {
        this.a = p8dVar;
        this.b = e9dVar;
        this.c = e9dVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        u8d q8dVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        p8d p8dVar = this.a;
        o8d o8dVar = p8dVar.a;
        o8dVar.d(animatedFraction);
        float b = o8dVar.b();
        PathInterpolator pathInterpolator = l8d.e;
        int i = Build.VERSION.SDK_INT;
        e9d e9dVar = this.b;
        if (i >= 34) {
            q8dVar = new t8d(e9dVar);
        } else if (i >= 30) {
            q8dVar = new s8d(e9dVar);
        } else if (i >= 29) {
            q8dVar = new r8d(e9dVar);
        } else {
            q8dVar = new q8d(e9dVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            b9d b9dVar = e9dVar.a;
            if (i3 == 0) {
                q8dVar.c(i2, b9dVar.f(i2));
            } else {
                fu5 f = b9dVar.f(i2);
                fu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                q8dVar.c(i2, e9d.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        l8d.g(this.e, q8dVar.b(), Collections.singletonList(p8dVar));
    }
}
