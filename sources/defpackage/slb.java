package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class slb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lmb b;

    public slb(lmb lmbVar, byte b) {
        this.a = b;
        this.b = lmbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        tg8 currentPeerView;
        byte b = this.a;
        lmb lmbVar = this.b;
        switch (b) {
            case 0:
                lmbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.l();
                zlb zlbVar = lmbVar.s;
                if (zlbVar != null) {
                    zlbVar.invalidate();
                }
                wg6 wg6Var = lmbVar.E0;
                if (wg6Var != null) {
                    wg6Var.F((1.0f - lmbVar.Z) * lmbVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.Y = floatValue;
                amb ambVar = lmbVar.w;
                if (ambVar != null && floatValue > 0.6f && hp5.c && ambVar.a) {
                    ambVar.a(false);
                }
                wg6 wg6Var2 = lmbVar.E0;
                if (wg6Var2 != null) {
                    wg6Var2.F((1.0f - lmbVar.Z) * lmbVar.Y);
                }
                lmbVar.l();
                zlb zlbVar2 = lmbVar.s;
                if (zlbVar2 != null) {
                    zlbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                lmbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.h0 = Utilities.i(lmbVar.d0 / nm.M(200.0f), 1.0f, 0.0f);
                bmb bmbVar = lmbVar.r0;
                if (bmbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = bmbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                lmbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lmbVar.w.invalidate();
                return;
        }
    }
}
