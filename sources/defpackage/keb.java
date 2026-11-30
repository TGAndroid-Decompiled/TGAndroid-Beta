package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class keb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final cfb b;

    public keb(cfb cfbVar, byte b) {
        this.a = b;
        this.b = cfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        m88 currentPeerView;
        byte b = this.a;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                cfbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.l();
                qeb qebVar = cfbVar.s;
                if (qebVar != null) {
                    qebVar.invalidate();
                }
                ab6 ab6Var = cfbVar.B0;
                if (ab6Var != null) {
                    ab6Var.F((1.0f - cfbVar.W) * cfbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.V = floatValue;
                reb rebVar = cfbVar.w;
                if (rebVar != null && floatValue > 0.6f && rj5.c && rebVar.a) {
                    rebVar.a(false);
                }
                ab6 ab6Var2 = cfbVar.B0;
                if (ab6Var2 != null) {
                    ab6Var2.F((1.0f - cfbVar.W) * cfbVar.V);
                }
                cfbVar.l();
                qeb qebVar2 = cfbVar.s;
                if (qebVar2 != null) {
                    qebVar2.invalidate();
                    return;
                }
                return;
            case 2:
                cfbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.e0 = Utilities.i(cfbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                seb sebVar = cfbVar.o0;
                if (sebVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = sebVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                cfbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cfbVar.w.invalidate();
                return;
        }
    }
}
