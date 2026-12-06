package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class g30 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public g30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        m5a m5aVar;
        n63 n63Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                gf0 gf0Var = (gf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gf0Var.setScaleX(floatValue);
                gf0Var.setScaleY(floatValue);
                if (!z) {
                    gf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                rc0 rc0Var = (rc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rc0Var.n0(false, floatValue2);
                if (z) {
                    ic0 ic0Var = rc0Var.a;
                    ic0Var.x = floatValue2;
                    ic0Var.invalidate();
                    return;
                }
                return;
            case 2:
                qd2 qd2Var = (qd2) obj;
                qd2Var.Hb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd2Var.invalidate();
                if (z && qd2Var.getParent() != null) {
                    ((View) qd2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                h73 h73Var = (h73) obj;
                h73Var.y = null;
                h73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h73Var.k();
                h73Var.l();
                h73Var.n.setCustomEmojiEnterProgress(Utilities.i(h73Var.j, 1.0f, 0.0f));
                h73Var.a.invalidate();
                h73Var.m.invalidateOutline();
                if (h73Var.x) {
                    h73Var.j(z, h73Var.j);
                    return;
                }
                return;
            case 4:
                g36 g36Var = (g36) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g36Var.e = floatValue3;
                if (!z) {
                    g36Var.c.setAlpha(1.0f - floatValue3);
                }
                g36Var.b.invalidate();
                return;
            case 5:
                f87 f87Var = (f87) obj;
                f87Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f87Var.invalidate();
                if (z) {
                    f87Var.requestLayout();
                    return;
                }
                return;
            case 6:
                kb7 kb7Var = (kb7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kb7Var.E = floatValue4;
                kb7Var.H.setAlpha(floatValue4);
                kb7Var.K.setAlpha(kb7Var.E);
                if (!z && (viewGroup = kb7Var.Z) != null) {
                    viewGroup.setAlpha(kb7Var.E);
                }
                kb7Var.F.invalidate();
                kb7Var.G.invalidate();
                return;
            case 7:
                o38 o38Var = (o38) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o38Var.e = floatValue5;
                if (!z) {
                    o38Var.c.setAlpha(1.0f - floatValue5);
                }
                o38Var.b.invalidate();
                return;
            case 8:
                n5a n5aVar = (n5a) obj;
                n5aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n5aVar.b.invalidate();
                n5aVar.c.invalidate();
                if (n5aVar.T) {
                    n5aVar.O.invalidate();
                }
                n5aVar.e();
                TextView textView = n5aVar.E;
                if (textView != null) {
                    textView.setAlpha(n5aVar.s);
                }
                if (!n5aVar.T && (m5aVar = n5aVar.O) != null && m5aVar.getSeekBarWaveform() != null) {
                    a6a seekBarWaveform = n5aVar.O.getSeekBarWaveform();
                    if (z) {
                        n63Var = n63.g;
                    } else {
                        n63Var = n63.i;
                    }
                    seekBarWaveform.L = n63Var.getInterpolation(Utilities.i(n5aVar.s * 1.25f, 1.0f, 0.0f));
                    qd2 qd2Var2 = seekBarWaveform.n;
                    if (qd2Var2 != null) {
                        qd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                mfb mfbVar = (mfb) obj;
                mfbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mfbVar.invalidate();
                if (z) {
                    mfbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                utb utbVar = (utb) obj;
                utbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eub eubVar = utbVar.C;
                if (eubVar != null) {
                    eubVar.invalidate();
                }
                aub aubVar = utbVar.W;
                if (aubVar != null && ((qd2) aubVar).getCurrentMessagesGroup() == null && z) {
                    ((qd2) utbVar.W).setSelectedBackgroundProgress(1.0f - utbVar.U);
                    return;
                }
                return;
            default:
                juc jucVar = (juc) obj;
                TextView[] textViewArr = jucVar.h;
                jucVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jucVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - jucVar.s);
                    textViewArr[0].setScaleX(1.0f - jucVar.s);
                    textViewArr[0].setScaleY(1.0f - jucVar.s);
                    textViewArr[1].setAlpha(jucVar.s);
                    textViewArr[1].setScaleX(jucVar.s);
                    textViewArr[1].setScaleY(jucVar.s);
                    return;
                }
                return;
        }
    }
}
