package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class n20 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public n20(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        a3a a3aVar;
        q53 q53Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ne0 ne0Var = (ne0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne0Var.setScaleX(floatValue);
                ne0Var.setScaleY(floatValue);
                if (!z) {
                    ne0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                yb0 yb0Var = (yb0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yb0Var.m0(false, floatValue2);
                if (z) {
                    pb0 pb0Var = yb0Var.a;
                    pb0Var.x = floatValue2;
                    pb0Var.invalidate();
                    return;
                }
                return;
            case 2:
                yc2 yc2Var = (yc2) obj;
                yc2Var.Fb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yc2Var.invalidate();
                if (z && yc2Var.getParent() != null) {
                    ((View) yc2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                k63 k63Var = (k63) obj;
                k63Var.y = null;
                k63Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k63Var.k();
                k63Var.l();
                k63Var.n.setCustomEmojiEnterProgress(Utilities.i(k63Var.j, 1.0f, 0.0f));
                k63Var.a.invalidate();
                k63Var.m.invalidateOutline();
                if (k63Var.x) {
                    k63Var.j(z, k63Var.j);
                    return;
                }
                return;
            case 4:
                w16 w16Var = (w16) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w16Var.e = floatValue3;
                if (!z) {
                    w16Var.c.setAlpha(1.0f - floatValue3);
                }
                w16Var.b.invalidate();
                return;
            case 5:
                u67 u67Var = (u67) obj;
                u67Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u67Var.invalidate();
                if (z) {
                    u67Var.requestLayout();
                    return;
                }
                return;
            case 6:
                z97 z97Var = (z97) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z97Var.E = floatValue4;
                z97Var.H.setAlpha(floatValue4);
                z97Var.K.setAlpha(z97Var.E);
                if (!z && (viewGroup = z97Var.Z) != null) {
                    viewGroup.setAlpha(z97Var.E);
                }
                z97Var.F.invalidate();
                z97Var.G.invalidate();
                return;
            case 7:
                g18 g18Var = (g18) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g18Var.e = floatValue5;
                if (!z) {
                    g18Var.c.setAlpha(1.0f - floatValue5);
                }
                g18Var.b.invalidate();
                return;
            case 8:
                b3a b3aVar = (b3a) obj;
                b3aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b3aVar.b.invalidate();
                b3aVar.c.invalidate();
                if (b3aVar.T) {
                    b3aVar.O.invalidate();
                }
                b3aVar.e();
                TextView textView = b3aVar.E;
                if (textView != null) {
                    textView.setAlpha(b3aVar.s);
                }
                if (!b3aVar.T && (a3aVar = b3aVar.O) != null && a3aVar.getSeekBarWaveform() != null) {
                    o3a seekBarWaveform = b3aVar.O.getSeekBarWaveform();
                    if (z) {
                        q53Var = q53.g;
                    } else {
                        q53Var = q53.i;
                    }
                    seekBarWaveform.L = q53Var.getInterpolation(Utilities.i(b3aVar.s * 1.25f, 1.0f, 0.0f));
                    yc2 yc2Var2 = seekBarWaveform.n;
                    if (yc2Var2 != null) {
                        yc2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                rcb rcbVar = (rcb) obj;
                rcbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rcbVar.invalidate();
                if (z) {
                    rcbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                crb crbVar = (crb) obj;
                crbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrb mrbVar = crbVar.C;
                if (mrbVar != null) {
                    mrbVar.invalidate();
                }
                irb irbVar = crbVar.W;
                if (irbVar != null && ((yc2) irbVar).getCurrentMessagesGroup() == null && z) {
                    ((yc2) crbVar.W).setSelectedBackgroundProgress(1.0f - crbVar.U);
                    return;
                }
                return;
            default:
                nrc nrcVar = (nrc) obj;
                TextView[] textViewArr = nrcVar.h;
                nrcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nrcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - nrcVar.s);
                    textViewArr[0].setScaleX(1.0f - nrcVar.s);
                    textViewArr[0].setScaleY(1.0f - nrcVar.s);
                    textViewArr[1].setAlpha(nrcVar.s);
                    textViewArr[1].setScaleX(nrcVar.s);
                    textViewArr[1].setScaleY(nrcVar.s);
                    return;
                }
                return;
        }
    }
}
