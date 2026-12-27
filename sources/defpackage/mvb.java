package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class mvb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ewb b;

    public mvb(ewb ewbVar, byte b) {
        this.a = b;
        this.b = ewbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        fn8 currentPeerView;
        byte b = this.a;
        ewb ewbVar = this.b;
        switch (b) {
            case 0:
                ewbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.l();
                svb svbVar = ewbVar.s;
                if (svbVar != null) {
                    svbVar.invalidate();
                }
                ym6 ym6Var = ewbVar.E0;
                if (ym6Var != null) {
                    ym6Var.F((1.0f - ewbVar.Z) * ewbVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.Y = floatValue;
                tvb tvbVar = ewbVar.w;
                if (tvbVar != null && floatValue > 0.6f && uu5.c && tvbVar.a) {
                    tvbVar.a(false);
                }
                ym6 ym6Var2 = ewbVar.E0;
                if (ym6Var2 != null) {
                    ym6Var2.F((1.0f - ewbVar.Z) * ewbVar.Y);
                }
                ewbVar.l();
                svb svbVar2 = ewbVar.s;
                if (svbVar2 != null) {
                    svbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                ewbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.h0 = Utilities.i(ewbVar.d0 / an.M(200.0f), 1.0f, 0.0f);
                uvb uvbVar = ewbVar.r0;
                if (uvbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = uvbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                ewbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewbVar.w.invalidate();
                return;
        }
    }
}
