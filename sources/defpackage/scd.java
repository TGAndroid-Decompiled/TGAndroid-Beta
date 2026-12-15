package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class scd implements ValueAnimator.AnimatorUpdateListener {
    public final ycd a;
    public final ndd b;
    public final ndd c;
    public final int d;
    public final View e;

    public scd(ycd ycdVar, ndd nddVar, ndd nddVar2, int i, View view) {
        this.a = ycdVar;
        this.b = nddVar;
        this.c = nddVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ddd zcdVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ycd ycdVar = this.a;
        xcd xcdVar = ycdVar.a;
        xcdVar.d(animatedFraction);
        float b = xcdVar.b();
        PathInterpolator pathInterpolator = ucd.e;
        int i = Build.VERSION.SDK_INT;
        ndd nddVar = this.b;
        if (i >= 34) {
            zcdVar = new cdd(nddVar);
        } else if (i >= 30) {
            zcdVar = new bdd(nddVar);
        } else if (i >= 29) {
            zcdVar = new add(nddVar);
        } else {
            zcdVar = new zcd(nddVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            kdd kddVar = nddVar.a;
            if (i3 == 0) {
                zcdVar.c(i2, kddVar.f(i2));
            } else {
                uw5 f = kddVar.f(i2);
                uw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                zcdVar.c(i2, ndd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        ucd.g(this.e, zcdVar.b(), Collections.singletonList(ycdVar));
    }
}
