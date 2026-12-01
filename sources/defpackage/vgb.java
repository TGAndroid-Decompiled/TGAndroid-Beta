package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class vgb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final nhb b;

    public vgb(nhb nhbVar, byte b) {
        this.a = b;
        this.b = nhbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        xa8 currentPeerView;
        byte b = this.a;
        nhb nhbVar = this.b;
        switch (b) {
            case 0:
                nhbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.l();
                bhb bhbVar = nhbVar.s;
                if (bhbVar != null) {
                    bhbVar.invalidate();
                }
                dd6 dd6Var = nhbVar.B0;
                if (dd6Var != null) {
                    dd6Var.F((1.0f - nhbVar.W) * nhbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.V = floatValue;
                chb chbVar = nhbVar.w;
                if (chbVar != null && floatValue > 0.6f && tl5.c && chbVar.a) {
                    chbVar.a(false);
                }
                dd6 dd6Var2 = nhbVar.B0;
                if (dd6Var2 != null) {
                    dd6Var2.F((1.0f - nhbVar.W) * nhbVar.V);
                }
                nhbVar.l();
                bhb bhbVar2 = nhbVar.s;
                if (bhbVar2 != null) {
                    bhbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                nhbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.e0 = Utilities.i(nhbVar.a0 / gl.M(200.0f), 1.0f, 0.0f);
                dhb dhbVar = nhbVar.o0;
                if (dhbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = dhbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                nhbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.w.invalidate();
                return;
        }
    }
}
