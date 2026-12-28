package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class e40 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public e40(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        m6a m6aVar;
        h63 h63Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cg0 cg0Var = (cg0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cg0Var.setScaleX(floatValue);
                cg0Var.setScaleY(floatValue);
                if (!z) {
                    cg0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                qd0 qd0Var = (qd0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd0Var.x0(false, floatValue2);
                if (z) {
                    hd0 hd0Var = qd0Var.a;
                    hd0Var.x = floatValue2;
                    hd0Var.invalidate();
                    return;
                }
                return;
            case 2:
                od2 od2Var = (od2) obj;
                od2Var.Rb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od2Var.invalidate();
                if (z && od2Var.getParent() != null) {
                    ((View) od2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                b73 b73Var = (b73) obj;
                b73Var.y = null;
                b73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b73Var.k();
                b73Var.l();
                b73Var.n.setCustomEmojiEnterProgress(Utilities.i(b73Var.j, 1.0f, 0.0f));
                b73Var.a.invalidate();
                b73Var.m.invalidateOutline();
                if (b73Var.x) {
                    b73Var.j(z, b73Var.j);
                    return;
                }
                return;
            case 4:
                r56 r56Var = (r56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r56Var.e = floatValue3;
                if (!z) {
                    r56Var.c.setAlpha(1.0f - floatValue3);
                }
                r56Var.b.invalidate();
                return;
            case 5:
                t97 t97Var = (t97) obj;
                t97Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t97Var.invalidate();
                if (z) {
                    t97Var.requestLayout();
                    return;
                }
                return;
            case 6:
                vc7 vc7Var = (vc7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vc7Var.H = floatValue4;
                vc7Var.K.setAlpha(floatValue4);
                vc7Var.N.setAlpha(vc7Var.H);
                if (!z && (viewGroup = vc7Var.c0) != null) {
                    viewGroup.setAlpha(vc7Var.H);
                }
                vc7Var.I.invalidate();
                vc7Var.J.invalidate();
                return;
            case 7:
                w58 w58Var = (w58) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w58Var.e = floatValue5;
                if (!z) {
                    w58Var.c.setAlpha(1.0f - floatValue5);
                }
                w58Var.b.invalidate();
                return;
            case 8:
                n6a n6aVar = (n6a) obj;
                n6aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n6aVar.b.invalidate();
                n6aVar.c.invalidate();
                if (n6aVar.W) {
                    n6aVar.R.invalidate();
                }
                n6aVar.e();
                TextView textView = n6aVar.H;
                if (textView != null) {
                    textView.setAlpha(n6aVar.s);
                }
                if (!n6aVar.W && (m6aVar = n6aVar.R) != null && m6aVar.getSeekBarWaveform() != null) {
                    d7a seekBarWaveform = n6aVar.R.getSeekBarWaveform();
                    if (z) {
                        h63Var = h63.g;
                    } else {
                        h63Var = h63.i;
                    }
                    seekBarWaveform.L = h63Var.getInterpolation(Utilities.i(n6aVar.s * 1.25f, 1.0f, 0.0f));
                    od2 od2Var2 = seekBarWaveform.n;
                    if (od2Var2 != null) {
                        od2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                cgb cgbVar = (cgb) obj;
                cgbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cgbVar.invalidate();
                if (z) {
                    cgbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                dhe dheVar = (dhe) obj;
                dheVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhe nheVar = dheVar.C;
                if (nheVar != null) {
                    nheVar.invalidate();
                }
                jhe jheVar = dheVar.W;
                if (jheVar != null && ((od2) jheVar).getCurrentMessagesGroup() == null && z) {
                    ((od2) dheVar.W).setSelectedBackgroundProgress(1.0f - dheVar.U);
                    return;
                }
                return;
            default:
                mjf mjfVar = (mjf) obj;
                TextView[] textViewArr = mjfVar.h;
                mjfVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mjfVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - mjfVar.s);
                    textViewArr[0].setScaleX(1.0f - mjfVar.s);
                    textViewArr[0].setScaleY(1.0f - mjfVar.s);
                    textViewArr[1].setAlpha(mjfVar.s);
                    textViewArr[1].setScaleX(mjfVar.s);
                    textViewArr[1].setScaleY(mjfVar.s);
                    return;
                }
                return;
        }
    }
}
