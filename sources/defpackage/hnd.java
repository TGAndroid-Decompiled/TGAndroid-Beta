package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class hnd implements ValueAnimator.AnimatorUpdateListener {
    public final nnd a;
    public final cod b;
    public final cod c;
    public final int d;
    public final View e;

    public hnd(nnd nndVar, cod codVar, cod codVar2, int i, View view) {
        this.a = nndVar;
        this.b = codVar;
        this.c = codVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        snd ondVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        nnd nndVar = this.a;
        mnd mndVar = nndVar.a;
        mndVar.d(animatedFraction);
        float b = mndVar.b();
        PathInterpolator pathInterpolator = jnd.e;
        int i = Build.VERSION.SDK_INT;
        cod codVar = this.b;
        if (i >= 34) {
            ondVar = new rnd(codVar);
        } else if (i >= 30) {
            ondVar = new qnd(codVar);
        } else if (i >= 29) {
            ondVar = new pnd(codVar);
        } else {
            ondVar = new ond(codVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            znd zndVar = codVar.a;
            if (i3 == 0) {
                ondVar.c(i2, zndVar.f(i2));
            } else {
                u16 f = zndVar.f(i2);
                u16 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                ondVar.c(i2, cod.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        jnd.g(this.e, ondVar.b(), Collections.singletonList(nndVar));
    }
}
