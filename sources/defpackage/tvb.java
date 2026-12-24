package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class tvb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lwb b;

    public tvb(lwb lwbVar, byte b) {
        this.a = b;
        this.b = lwbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        jn8 currentPeerView;
        byte b = this.a;
        lwb lwbVar = this.b;
        switch (b) {
            case 0:
                lwbVar.Y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.l();
                zvb zvbVar = lwbVar.s;
                if (zvbVar != null) {
                    zvbVar.invalidate();
                }
                fn6 fn6Var = lwbVar.E0;
                if (fn6Var != null) {
                    fn6Var.F((1.0f - lwbVar.Z) * lwbVar.Y);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.Y = floatValue;
                awb awbVar = lwbVar.w;
                if (awbVar != null && floatValue > 0.6f && dv5.c && awbVar.a) {
                    awbVar.a(false);
                }
                fn6 fn6Var2 = lwbVar.E0;
                if (fn6Var2 != null) {
                    fn6Var2.F((1.0f - lwbVar.Z) * lwbVar.Y);
                }
                lwbVar.l();
                zvb zvbVar2 = lwbVar.s;
                if (zvbVar2 != null) {
                    zvbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                lwbVar.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.h0 = Utilities.i(lwbVar.d0 / cn.M(200.0f), 1.0f, 0.0f);
                bwb bwbVar = lwbVar.r0;
                if (bwbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = bwbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                lwbVar.i0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwbVar.w.invalidate();
                return;
        }
    }
}
