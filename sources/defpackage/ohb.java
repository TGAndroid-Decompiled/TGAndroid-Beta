package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class ohb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gib b;

    public ohb(gib gibVar, byte b) {
        this.a = b;
        this.b = gibVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        nb8 currentPeerView;
        byte b = this.a;
        gib gibVar = this.b;
        switch (b) {
            case 0:
                gibVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar.l();
                uhb uhbVar = gibVar.s;
                if (uhbVar != null) {
                    uhbVar.invalidate();
                }
                wd6 wd6Var = gibVar.B0;
                if (wd6Var != null) {
                    wd6Var.F((1.0f - gibVar.W) * gibVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar.V = floatValue;
                vhb vhbVar = gibVar.w;
                if (vhbVar != null && floatValue > 0.6f && mm5.c && vhbVar.a) {
                    vhbVar.a(false);
                }
                wd6 wd6Var2 = gibVar.B0;
                if (wd6Var2 != null) {
                    wd6Var2.F((1.0f - gibVar.W) * gibVar.V);
                }
                gibVar.l();
                uhb uhbVar2 = gibVar.s;
                if (uhbVar2 != null) {
                    uhbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                gibVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar.e0 = Utilities.i(gibVar.a0 / ol.M(200.0f), 1.0f, 0.0f);
                whb whbVar = gibVar.o0;
                if (whbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = whbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                gibVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gibVar.w.invalidate();
                return;
        }
    }
}
