package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class rtb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final kub b;

    public rtb(kub kubVar, byte b) {
        this.a = b;
        this.b = kubVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        xl8 currentPeerView;
        byte b = this.a;
        kub kubVar = this.b;
        switch (b) {
            case 0:
                kubVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar.l();
                ytb ytbVar = kubVar.s;
                if (ytbVar != null) {
                    ytbVar.invalidate();
                }
                wl6 wl6Var = kubVar.E0;
                if (wl6Var != null) {
                    wl6Var.F((1.0f - kubVar.Z) * kubVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar.Y = floatValue;
                ztb ztbVar = kubVar.w;
                if (ztbVar != null && floatValue > 0.6f && wt5.c && ztbVar.a) {
                    ztbVar.a(false);
                }
                wl6 wl6Var2 = kubVar.E0;
                if (wl6Var2 != null) {
                    wl6Var2.F((1.0f - kubVar.Z) * kubVar.Y);
                }
                kubVar.l();
                ytb ytbVar2 = kubVar.s;
                if (ytbVar2 != null) {
                    ytbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                kubVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar.h0 = Utilities.i(kubVar.d0 / cm.M(200.0f), 1.0f, 0.0f);
                aub aubVar = kubVar.r0;
                if (aubVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = aubVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                kubVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kubVar.w.invalidate();
                return;
        }
    }
}
