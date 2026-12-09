package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class hkb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zkb b;

    public hkb(zkb zkbVar, byte b) {
        this.a = b;
        this.b = zkbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ie8 currentPeerView;
        byte b = this.a;
        zkb zkbVar = this.b;
        switch (b) {
            case 0:
                zkbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.l();
                nkb nkbVar = zkbVar.s;
                if (nkbVar != null) {
                    nkbVar.invalidate();
                }
                sf6 sf6Var = zkbVar.B0;
                if (sf6Var != null) {
                    sf6Var.F((1.0f - zkbVar.W) * zkbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.V = floatValue;
                okb okbVar = zkbVar.w;
                if (okbVar != null && floatValue > 0.6f && fo5.c && okbVar.a) {
                    okbVar.a(false);
                }
                sf6 sf6Var2 = zkbVar.B0;
                if (sf6Var2 != null) {
                    sf6Var2.F((1.0f - zkbVar.W) * zkbVar.V);
                }
                zkbVar.l();
                nkb nkbVar2 = zkbVar.s;
                if (nkbVar2 != null) {
                    nkbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                zkbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.e0 = Utilities.i(zkbVar.a0 / bm.M(200.0f), 1.0f, 0.0f);
                pkb pkbVar = zkbVar.o0;
                if (pkbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = pkbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                zkbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zkbVar.w.invalidate();
                return;
        }
    }
}
