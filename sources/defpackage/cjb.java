package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class cjb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final ujb b;

    public cjb(ujb ujbVar, byte b) {
        this.a = b;
        this.b = ujbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        wc8 currentPeerView;
        byte b = this.a;
        ujb ujbVar = this.b;
        switch (b) {
            case 0:
                ujbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.l();
                ijb ijbVar = ujbVar.s;
                if (ijbVar != null) {
                    ijbVar.invalidate();
                }
                ie6 ie6Var = ujbVar.B0;
                if (ie6Var != null) {
                    ie6Var.F((1.0f - ujbVar.W) * ujbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.V = floatValue;
                jjb jjbVar = ujbVar.w;
                if (jjbVar != null && floatValue > 0.6f && vm5.c && jjbVar.a) {
                    jjbVar.a(false);
                }
                ie6 ie6Var2 = ujbVar.B0;
                if (ie6Var2 != null) {
                    ie6Var2.F((1.0f - ujbVar.W) * ujbVar.V);
                }
                ujbVar.l();
                ijb ijbVar2 = ujbVar.s;
                if (ijbVar2 != null) {
                    ijbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                ujbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.e0 = Utilities.i(ujbVar.a0 / pl.M(200.0f), 1.0f, 0.0f);
                kjb kjbVar = ujbVar.o0;
                if (kjbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = kjbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                ujbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujbVar.w.invalidate();
                return;
        }
    }
}
