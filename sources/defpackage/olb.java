package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class olb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gmb b;

    public olb(gmb gmbVar, byte b) {
        this.a = b;
        this.b = gmbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        bf8 currentPeerView;
        byte b = this.a;
        gmb gmbVar = this.b;
        switch (b) {
            case 0:
                gmbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.l();
                ulb ulbVar = gmbVar.s;
                if (ulbVar != null) {
                    ulbVar.invalidate();
                }
                ng6 ng6Var = gmbVar.B0;
                if (ng6Var != null) {
                    ng6Var.F((1.0f - gmbVar.W) * gmbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.V = floatValue;
                vlb vlbVar = gmbVar.w;
                if (vlbVar != null && floatValue > 0.6f && zo5.c && vlbVar.a) {
                    vlbVar.a(false);
                }
                ng6 ng6Var2 = gmbVar.B0;
                if (ng6Var2 != null) {
                    ng6Var2.F((1.0f - gmbVar.W) * gmbVar.V);
                }
                gmbVar.l();
                ulb ulbVar2 = gmbVar.s;
                if (ulbVar2 != null) {
                    ulbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                gmbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.e0 = Utilities.i(gmbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                wlb wlbVar = gmbVar.o0;
                if (wlbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = wlbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                gmbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmbVar.w.invalidate();
                return;
        }
    }
}
