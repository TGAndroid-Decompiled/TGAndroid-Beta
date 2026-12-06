package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class ljb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final dkb b;

    public ljb(dkb dkbVar, byte b) {
        this.a = b;
        this.b = dkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        dd8 currentPeerView;
        byte b = this.a;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                dkbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.l();
                rjb rjbVar = dkbVar.s;
                if (rjbVar != null) {
                    rjbVar.invalidate();
                }
                ne6 ne6Var = dkbVar.B0;
                if (ne6Var != null) {
                    ne6Var.F((1.0f - dkbVar.W) * dkbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.V = floatValue;
                sjb sjbVar = dkbVar.w;
                if (sjbVar != null && floatValue > 0.6f && bn5.c && sjbVar.a) {
                    sjbVar.a(false);
                }
                ne6 ne6Var2 = dkbVar.B0;
                if (ne6Var2 != null) {
                    ne6Var2.F((1.0f - dkbVar.W) * dkbVar.V);
                }
                dkbVar.l();
                rjb rjbVar2 = dkbVar.s;
                if (rjbVar2 != null) {
                    rjbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                dkbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.e0 = Utilities.i(dkbVar.a0 / ul.M(200.0f), 1.0f, 0.0f);
                tjb tjbVar = dkbVar.o0;
                if (tjbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = tjbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                dkbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dkbVar.w.invalidate();
                return;
        }
    }
}
