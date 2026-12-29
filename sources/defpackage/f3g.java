package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class f3g implements ValueAnimator.AnimatorUpdateListener {
    public final m3g a;
    public final b4g b;
    public final b4g c;
    public final int d;
    public final View e;

    public f3g(m3g m3gVar, b4g b4gVar, b4g b4gVar2, int i, View view) {
        this.a = m3gVar;
        this.b = b4gVar;
        this.c = b4gVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        r3g n3gVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        m3g m3gVar = this.a;
        l3g l3gVar = m3gVar.a;
        l3gVar.d(animatedFraction);
        float b = l3gVar.b();
        PathInterpolator pathInterpolator = h3g.e;
        int i = Build.VERSION.SDK_INT;
        b4g b4gVar = this.b;
        if (i >= 34) {
            n3gVar = new q3g(b4gVar);
        } else if (i >= 30) {
            n3gVar = new p3g(b4gVar);
        } else if (i >= 29) {
            n3gVar = new o3g(b4gVar);
        } else {
            n3gVar = new n3g(b4gVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            y3g y3gVar = b4gVar.a;
            if (i3 == 0) {
                n3gVar.c(i2, y3gVar.f(i2));
            } else {
                ex5 f = y3gVar.f(i2);
                ex5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                n3gVar.c(i2, b4g.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        h3g.g(this.e, n3gVar.b(), Collections.singletonList(m3gVar));
    }
}
