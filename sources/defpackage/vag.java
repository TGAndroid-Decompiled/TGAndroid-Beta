package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class vag implements ValueAnimator.AnimatorUpdateListener {
    public final bbg a;
    public final qbg b;
    public final qbg c;
    public final int d;
    public final View e;

    public vag(bbg bbgVar, qbg qbgVar, qbg qbgVar2, int i, View view) {
        this.a = bbgVar;
        this.b = qbgVar;
        this.c = qbgVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        gbg cbgVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        bbg bbgVar = this.a;
        abg abgVar = bbgVar.a;
        abgVar.d(animatedFraction);
        float b = abgVar.b();
        PathInterpolator pathInterpolator = xag.e;
        int i = Build.VERSION.SDK_INT;
        qbg qbgVar = this.b;
        if (i >= 34) {
            cbgVar = new fbg(qbgVar);
        } else if (i >= 30) {
            cbgVar = new ebg(qbgVar);
        } else if (i >= 29) {
            cbgVar = new dbg(qbgVar);
        } else {
            cbgVar = new cbg(qbgVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            nbg nbgVar = qbgVar.a;
            if (i3 == 0) {
                cbgVar.c(i2, nbgVar.f(i2));
            } else {
                ut5 f = nbgVar.f(i2);
                ut5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                cbgVar.c(i2, qbg.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        xag.g(this.e, cbgVar.b(), Collections.singletonList(bbgVar));
    }
}
