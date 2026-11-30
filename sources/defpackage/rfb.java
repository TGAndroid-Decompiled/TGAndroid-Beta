package defpackage;

import android.animation.ValueAnimator;
import org.telegram.messenger.Utilities;
public final class rfb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final jgb b;

    public rfb(jgb jgbVar, byte b) {
        this.a = b;
        this.b = jgbVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t98 currentPeerView;
        byte b = this.a;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                jgbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.l();
                xfb xfbVar = jgbVar.s;
                if (xfbVar != null) {
                    xfbVar.invalidate();
                }
                fc6 fc6Var = jgbVar.B0;
                if (fc6Var != null) {
                    fc6Var.F((1.0f - jgbVar.W) * jgbVar.V);
                    return;
                }
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.V = floatValue;
                yfb yfbVar = jgbVar.w;
                if (yfbVar != null && floatValue > 0.6f && vk5.c && yfbVar.a) {
                    yfbVar.a(false);
                }
                fc6 fc6Var2 = jgbVar.B0;
                if (fc6Var2 != null) {
                    fc6Var2.F((1.0f - jgbVar.W) * jgbVar.V);
                }
                jgbVar.l();
                xfb xfbVar2 = jgbVar.s;
                if (xfbVar2 != null) {
                    xfbVar2.invalidate();
                    return;
                }
                return;
            case 2:
                jgbVar.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.e0 = Utilities.i(jgbVar.a0 / hl.M(200.0f), 1.0f, 0.0f);
                zfb zfbVar = jgbVar.o0;
                if (zfbVar == null) {
                    currentPeerView = null;
                } else {
                    currentPeerView = zfbVar.getCurrentPeerView();
                }
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                    return;
                }
                return;
            default:
                jgbVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgbVar.w.invalidate();
                return;
        }
    }
}
