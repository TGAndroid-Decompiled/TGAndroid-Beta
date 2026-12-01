package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class sgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final khb b;

    public sgb(khb khbVar, byte b) {
        this.a = b;
        this.b = khbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ua8 currentPeerView;
        byte b = this.a;
        khb khbVar = this.b;
        switch (b) {
            case 0:
                khbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar.l();
                ygb ygbVar = khbVar.s;
                if (ygbVar != null) {
                    ygbVar.invalidate();
                }
                cd6 cd6Var = khbVar.B0;
                if (cd6Var != null) {
                    cd6Var.F((1.0f - khbVar.W) * khbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar.V = floatValue;
                zgb zgbVar = khbVar.w;
                if (zgbVar != null && floatValue > 0.6f && sl5.c && zgbVar.a) {
                    zgbVar.a(false);
                }
                cd6 cd6Var2 = khbVar.B0;
                if (cd6Var2 != null) {
                    cd6Var2.F((1.0f - khbVar.W) * khbVar.V);
                }
                khbVar.l();
                ygb ygbVar2 = khbVar.s;
                if (ygbVar2 != null) {
                    ygbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                khbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar.e0 = Utilities.i(khbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                ahb ahbVar = khbVar.o0;
                if (ahbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = ahbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                khbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                khbVar.w.invalidate();
                return;
        }
    }
}
