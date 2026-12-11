package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class ckb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ukb b;

    public ckb(ukb ukbVar, byte b) {
        this.a = b;
        this.b = ukbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        zd8 currentPeerView;
        byte b = this.a;
        ukb ukbVar = this.b;
        switch (b) {
            case 0:
                ukbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar.l();
                ikb ikbVar = ukbVar.s;
                if (ikbVar != null) {
                    ikbVar.invalidate();
                }
                rf6 rf6Var = ukbVar.B0;
                if (rf6Var != null) {
                    rf6Var.F((1.0f - ukbVar.W) * ukbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar.V = floatValue;
                jkb jkbVar = ukbVar.w;
                if (jkbVar != null && floatValue > 0.6f && eo5.c && jkbVar.a) {
                    jkbVar.a(false);
                }
                rf6 rf6Var2 = ukbVar.B0;
                if (rf6Var2 != null) {
                    rf6Var2.F((1.0f - ukbVar.W) * ukbVar.V);
                }
                ukbVar.l();
                ikb ikbVar2 = ukbVar.s;
                if (ikbVar2 != null) {
                    ikbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                ukbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar.e0 = Utilities.i(ukbVar.a0 / am.M(200.0f), 1.0f, 0.0f);
                kkb kkbVar = ukbVar.o0;
                if (kkbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = kkbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                ukbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ukbVar.w.invalidate();
                return;
        }
    }
}
