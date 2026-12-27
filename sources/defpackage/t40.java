package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class t40 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public t40(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        hga hgaVar;
        d93 d93Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                vg0 vg0Var = (vg0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg0Var.setScaleX(floatValue);
                vg0Var.setScaleY(floatValue);
                if (!z) {
                    vg0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                ge0 ge0Var = (ge0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ge0Var.x0(false, floatValue2);
                if (z) {
                    xd0 xd0Var = ge0Var.a;
                    xd0Var.x = floatValue2;
                    xd0Var.invalidate();
                    return;
                }
                return;
            case 2:
                wf2 wf2Var = (wf2) obj;
                wf2Var.Rb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wf2Var.invalidate();
                if (z && wf2Var.getParent() != null) {
                    ((View) wf2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                x93 x93Var = (x93) obj;
                x93Var.y = null;
                x93Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x93Var.k();
                x93Var.l();
                x93Var.n.setCustomEmojiEnterProgress(Utilities.i(x93Var.j, 1.0f, 0.0f));
                x93Var.a.invalidate();
                x93Var.m.invalidateOutline();
                if (x93Var.x) {
                    x93Var.j(z, x93Var.j);
                    return;
                }
                return;
            case 4:
                pb6 pb6Var = (pb6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pb6Var.e = floatValue3;
                if (!z) {
                    pb6Var.c.setAlpha(1.0f - floatValue3);
                }
                pb6Var.b.invalidate();
                return;
            case 5:
                rg7 rg7Var = (rg7) obj;
                rg7Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rg7Var.invalidate();
                if (z) {
                    rg7Var.requestLayout();
                    return;
                }
                return;
            case 6:
                vj7 vj7Var = (vj7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vj7Var.H = floatValue4;
                vj7Var.K.setAlpha(floatValue4);
                vj7Var.N.setAlpha(vj7Var.H);
                if (!z && (viewGroup = vj7Var.c0) != null) {
                    viewGroup.setAlpha(vj7Var.H);
                }
                vj7Var.I.invalidate();
                vj7Var.J.invalidate();
                return;
            case 7:
                qd8 qd8Var = (qd8) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd8Var.e = floatValue5;
                if (!z) {
                    qd8Var.c.setAlpha(1.0f - floatValue5);
                }
                qd8Var.b.invalidate();
                return;
            case 8:
                iga igaVar = (iga) obj;
                igaVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                igaVar.b.invalidate();
                igaVar.c.invalidate();
                if (igaVar.W) {
                    igaVar.R.invalidate();
                }
                igaVar.e();
                TextView textView = igaVar.H;
                if (textView != null) {
                    textView.setAlpha(igaVar.s);
                }
                if (!igaVar.W && (hgaVar = igaVar.R) != null && hgaVar.getSeekBarWaveform() != null) {
                    yga seekBarWaveform = igaVar.R.getSeekBarWaveform();
                    if (z) {
                        d93Var = d93.g;
                    } else {
                        d93Var = d93.i;
                    }
                    seekBarWaveform.L = d93Var.getInterpolation(Utilities.i(igaVar.s * 1.25f, 1.0f, 0.0f));
                    wf2 wf2Var2 = seekBarWaveform.n;
                    if (wf2Var2 != null) {
                        wf2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                mrb mrbVar = (mrb) obj;
                mrbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrbVar.invalidate();
                if (z) {
                    mrbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                rpd rpdVar = (rpd) obj;
                rpdVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bqd bqdVar = rpdVar.C;
                if (bqdVar != null) {
                    bqdVar.invalidate();
                }
                xpd xpdVar = rpdVar.W;
                if (xpdVar != null && ((wf2) xpdVar).getCurrentMessagesGroup() == null && z) {
                    ((wf2) rpdVar.W).setSelectedBackgroundProgress(1.0f - rpdVar.U);
                    return;
                }
                return;
            default:
                ate ateVar = (ate) obj;
                TextView[] textViewArr = ateVar.h;
                ateVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ateVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - ateVar.s);
                    textViewArr[0].setScaleX(1.0f - ateVar.s);
                    textViewArr[0].setScaleY(1.0f - ateVar.s);
                    textViewArr[1].setAlpha(ateVar.s);
                    textViewArr[1].setScaleX(ateVar.s);
                    textViewArr[1].setScaleY(ateVar.s);
                    return;
                }
                return;
        }
    }
}
