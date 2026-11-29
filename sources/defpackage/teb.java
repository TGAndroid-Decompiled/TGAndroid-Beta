package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class teb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final lfb b;

    public teb(lfb lfbVar, byte b) {
        this.a = b;
        this.b = lfbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        x88 currentPeerView;
        byte b = this.a;
        lfb lfbVar = this.b;
        switch (b) {
            case 0:
                lfbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar.l();
                zeb zebVar = lfbVar.s;
                if (zebVar != null) {
                    zebVar.invalidate();
                }
                wb6 wb6Var = lfbVar.B0;
                if (wb6Var != null) {
                    wb6Var.F((1.0f - lfbVar.W) * lfbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar.V = floatValue;
                afb afbVar = lfbVar.w;
                if (afbVar != null && floatValue > 0.6f && mk5.c && afbVar.a) {
                    afbVar.a(false);
                }
                wb6 wb6Var2 = lfbVar.B0;
                if (wb6Var2 != null) {
                    wb6Var2.F((1.0f - lfbVar.W) * lfbVar.V);
                }
                lfbVar.l();
                zeb zebVar2 = lfbVar.s;
                if (zebVar2 != null) {
                    zebVar2.invalidate();
                    return;
                }
                return;
            case 2:
                lfbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar.e0 = Utilities.i(lfbVar.a0 / hm.L(200.0f), 1.0f, 0.0f);
                bfb bfbVar = lfbVar.o0;
                if (bfbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = bfbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                lfbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lfbVar.w.invalidate();
                return;
        }
    }
}
