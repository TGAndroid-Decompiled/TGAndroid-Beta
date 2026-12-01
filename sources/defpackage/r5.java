package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.ActionBar.a;
public final class r5 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final a b;

    public r5(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        r6 r6Var;
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                r89 r89Var = aVar.f1;
                if (r89Var != null) {
                    r89Var.run();
                    return;
                }
                return;
            case 1:
                r89 r89Var2 = aVar.f1;
                if (r89Var2 != null) {
                    r89Var2.run();
                    return;
                }
                return;
            case 2:
                aVar.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (aVar.a != null && aVar.S0) {
                    float M = gl.M(23.0f);
                    float V1 = gl.V1(aVar.p0, gl.M(18.33f), gl.M(23.0f));
                    aVar.a.t(V1, M, M, V1);
                    aVar.invalidate();
                }
                if (aVar.Q0 && (r6Var = aVar.F) != null) {
                    r6Var.setTranslationX(-gl.S1(gl.M(10.0f), gl.M(5.0f), aVar.p0));
                }
                r89 r89Var3 = aVar.f1;
                if (r89Var3 != null) {
                    r89Var3.run();
                    return;
                }
                return;
            case 3:
                aVar.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                return;
            default:
                aVar.G1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aVar.m();
                return;
        }
    }
}
