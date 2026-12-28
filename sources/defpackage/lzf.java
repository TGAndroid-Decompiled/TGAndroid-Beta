package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class lzf implements ValueAnimator.AnimatorUpdateListener {
    public final rzf a;
    public final g0g b;
    public final g0g c;
    public final int d;
    public final View e;

    public lzf(rzf rzfVar, g0g g0gVar, g0g g0gVar2, int i, View view) {
        this.a = rzfVar;
        this.b = g0gVar;
        this.c = g0gVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        wzf szfVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        rzf rzfVar = this.a;
        qzf qzfVar = rzfVar.a;
        qzfVar.d(animatedFraction);
        float b = qzfVar.b();
        PathInterpolator pathInterpolator = nzf.e;
        int i = Build.VERSION.SDK_INT;
        g0g g0gVar = this.b;
        if (i >= 34) {
            szfVar = new vzf(g0gVar);
        } else if (i >= 30) {
            szfVar = new uzf(g0gVar);
        } else if (i >= 29) {
            szfVar = new tzf(g0gVar);
        } else {
            szfVar = new szf(g0gVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            d0g d0gVar = g0gVar.a;
            if (i3 == 0) {
                szfVar.c(i2, d0gVar.f(i2));
            } else {
                dx5 f = d0gVar.f(i2);
                dx5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                szfVar.c(i2, g0g.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        nzf.g(this.e, szfVar.b(), Collections.singletonList(rzfVar));
    }
}
