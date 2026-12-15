package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class k30 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public k30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        g7a g7aVar;
        f73 f73Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                mf0 mf0Var = (mf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf0Var.setScaleX(floatValue);
                mf0Var.setScaleY(floatValue);
                if (!z) {
                    mf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                xc0 xc0Var = (xc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc0Var.q0(false, floatValue2);
                if (z) {
                    oc0 oc0Var = xc0Var.a;
                    oc0Var.x = floatValue2;
                    oc0Var.invalidate();
                    return;
                }
                return;
            case 2:
                yd2 yd2Var = (yd2) obj;
                yd2Var.Kb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd2Var.invalidate();
                if (z && yd2Var.getParent() != null) {
                    ((View) yd2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                z73 z73Var = (z73) obj;
                z73Var.y = null;
                z73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z73Var.k();
                z73Var.l();
                z73Var.n.setCustomEmojiEnterProgress(Utilities.i(z73Var.j, 1.0f, 0.0f));
                z73Var.a.invalidate();
                z73Var.m.invalidateOutline();
                if (z73Var.x) {
                    z73Var.j(z, z73Var.j);
                    return;
                }
                return;
            case 4:
                i56 i56Var = (i56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i56Var.e = floatValue3;
                if (!z) {
                    i56Var.c.setAlpha(1.0f - floatValue3);
                }
                i56Var.b.invalidate();
                return;
            case 5:
                w97 w97Var = (w97) obj;
                w97Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w97Var.invalidate();
                if (z) {
                    w97Var.requestLayout();
                    return;
                }
                return;
            case 6:
                cd7 cd7Var = (cd7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cd7Var.E = floatValue4;
                cd7Var.H.setAlpha(floatValue4);
                cd7Var.K.setAlpha(cd7Var.E);
                if (!z && (viewGroup = cd7Var.Z) != null) {
                    viewGroup.setAlpha(cd7Var.E);
                }
                cd7Var.F.invalidate();
                cd7Var.G.invalidate();
                return;
            case 7:
                q58 q58Var = (q58) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q58Var.e = floatValue5;
                if (!z) {
                    q58Var.c.setAlpha(1.0f - floatValue5);
                }
                q58Var.b.invalidate();
                return;
            case 8:
                h7a h7aVar = (h7a) obj;
                h7aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7aVar.b.invalidate();
                h7aVar.c.invalidate();
                if (h7aVar.T) {
                    h7aVar.O.invalidate();
                }
                h7aVar.e();
                TextView textView = h7aVar.E;
                if (textView != null) {
                    textView.setAlpha(h7aVar.s);
                }
                if (!h7aVar.T && (g7aVar = h7aVar.O) != null && g7aVar.getSeekBarWaveform() != null) {
                    w7a seekBarWaveform = h7aVar.O.getSeekBarWaveform();
                    if (z) {
                        f73Var = f73.g;
                    } else {
                        f73Var = f73.i;
                    }
                    seekBarWaveform.L = f73Var.getInterpolation(Utilities.i(h7aVar.s * 1.25f, 1.0f, 0.0f));
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                yhb yhbVar = (yhb) obj;
                yhbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yhbVar.invalidate();
                if (z) {
                    yhbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                iwb iwbVar = (iwb) obj;
                iwbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                swb swbVar = iwbVar.C;
                if (swbVar != null) {
                    swbVar.invalidate();
                }
                owb owbVar = iwbVar.W;
                if (owbVar != null && ((yd2) owbVar).getCurrentMessagesGroup() == null && z) {
                    ((yd2) iwbVar.W).setSelectedBackgroundProgress(1.0f - iwbVar.U);
                    return;
                }
                return;
            default:
                wwc wwcVar = (wwc) obj;
                TextView[] textViewArr = wwcVar.h;
                wwcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wwcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - wwcVar.s);
                    textViewArr[0].setScaleX(1.0f - wwcVar.s);
                    textViewArr[0].setScaleY(1.0f - wwcVar.s);
                    textViewArr[1].setAlpha(wwcVar.s);
                    textViewArr[1].setScaleX(wwcVar.s);
                    textViewArr[1].setScaleY(wwcVar.s);
                    return;
                }
                return;
        }
    }
}
