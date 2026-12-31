package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class oeb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final efb b;

    public oeb(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        xb8 currentPeerView;
        byte b = this.a;
        efb efbVar = this.b;
        switch (b) {
            case 0:
                efbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.l();
                teb tebVar = efbVar.s;
                if (tebVar != null) {
                    tebVar.invalidate();
                }
                id6 id6Var = efbVar.E0;
                if (id6Var != null) {
                    id6Var.F((1.0f - efbVar.Z) * efbVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.Y = floatValue;
                ueb uebVar = efbVar.w;
                if (uebVar != null && floatValue > 0.6f && dm5.c && uebVar.a) {
                    uebVar.a(false);
                }
                id6 id6Var2 = efbVar.E0;
                if (id6Var2 != null) {
                    id6Var2.F((1.0f - efbVar.Z) * efbVar.Y);
                }
                efbVar.l();
                teb tebVar2 = efbVar.s;
                if (tebVar2 != null) {
                    tebVar2.invalidate();
                    return;
                }
                return;
            case 2:
                efbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.h0 = Utilities.i(efbVar.d0 / pm.M(200.0f), 1.0f, 0.0f);
                veb vebVar = efbVar.r0;
                if (vebVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = vebVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                efbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efbVar.w.invalidate();
                return;
        }
    }
}
