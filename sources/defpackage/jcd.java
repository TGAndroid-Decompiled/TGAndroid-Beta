package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class jcd implements ValueAnimator.AnimatorUpdateListener {
    public final pcd a;
    public final edd b;
    public final edd c;
    public final int d;
    public final View e;

    public jcd(pcd pcdVar, edd eddVar, edd eddVar2, int i, View view) {
        this.a = pcdVar;
        this.b = eddVar;
        this.c = eddVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ucd qcdVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        pcd pcdVar = this.a;
        ocd ocdVar = pcdVar.a;
        ocdVar.d(animatedFraction);
        float b = ocdVar.b();
        PathInterpolator pathInterpolator = lcd.e;
        int i = Build.VERSION.SDK_INT;
        edd eddVar = this.b;
        if (i >= 34) {
            qcdVar = new tcd(eddVar);
        } else if (i >= 30) {
            qcdVar = new scd(eddVar);
        } else if (i >= 29) {
            qcdVar = new rcd(eddVar);
        } else {
            qcdVar = new qcd(eddVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            bdd bddVar = eddVar.a;
            if (i3 == 0) {
                qcdVar.c(i2, bddVar.f(i2));
            } else {
                sw5 f = bddVar.f(i2);
                sw5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                qcdVar.c(i2, edd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        lcd.g(this.e, qcdVar.b(), Collections.singletonList(pcdVar));
    }
}
