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
        c7a c7aVar;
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
                f56 f56Var = (f56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f56Var.e = floatValue3;
                if (!z) {
                    f56Var.c.setAlpha(1.0f - floatValue3);
                }
                f56Var.b.invalidate();
                return;
            case 5:
                s97 s97Var = (s97) obj;
                s97Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s97Var.invalidate();
                if (z) {
                    s97Var.requestLayout();
                    return;
                }
                return;
            case 6:
                yc7 yc7Var = (yc7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yc7Var.E = floatValue4;
                yc7Var.H.setAlpha(floatValue4);
                yc7Var.K.setAlpha(yc7Var.E);
                if (!z && (viewGroup = yc7Var.Z) != null) {
                    viewGroup.setAlpha(yc7Var.E);
                }
                yc7Var.F.invalidate();
                yc7Var.G.invalidate();
                return;
            case 7:
                m58 m58Var = (m58) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m58Var.e = floatValue5;
                if (!z) {
                    m58Var.c.setAlpha(1.0f - floatValue5);
                }
                m58Var.b.invalidate();
                return;
            case 8:
                d7a d7aVar = (d7a) obj;
                d7aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d7aVar.b.invalidate();
                d7aVar.c.invalidate();
                if (d7aVar.T) {
                    d7aVar.O.invalidate();
                }
                d7aVar.e();
                TextView textView = d7aVar.E;
                if (textView != null) {
                    textView.setAlpha(d7aVar.s);
                }
                if (!d7aVar.T && (c7aVar = d7aVar.O) != null && c7aVar.getSeekBarWaveform() != null) {
                    s7a seekBarWaveform = d7aVar.O.getSeekBarWaveform();
                    if (z) {
                        f73Var = f73.g;
                    } else {
                        f73Var = f73.i;
                    }
                    seekBarWaveform.L = f73Var.getInterpolation(Utilities.i(d7aVar.s * 1.25f, 1.0f, 0.0f));
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ohb ohbVar = (ohb) obj;
                ohbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ohbVar.invalidate();
                if (z) {
                    ohbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                zvb zvbVar = (zvb) obj;
                zvbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jwb jwbVar = zvbVar.C;
                if (jwbVar != null) {
                    jwbVar.invalidate();
                }
                fwb fwbVar = zvbVar.W;
                if (fwbVar != null && ((yd2) fwbVar).getCurrentMessagesGroup() == null && z) {
                    ((yd2) zvbVar.W).setSelectedBackgroundProgress(1.0f - zvbVar.U);
                    return;
                }
                return;
            default:
                lwc lwcVar = (lwc) obj;
                TextView[] textViewArr = lwcVar.h;
                lwcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lwcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - lwcVar.s);
                    textViewArr[0].setScaleX(1.0f - lwcVar.s);
                    textViewArr[0].setScaleY(1.0f - lwcVar.s);
                    textViewArr[1].setAlpha(lwcVar.s);
                    textViewArr[1].setScaleX(lwcVar.s);
                    textViewArr[1].setScaleY(lwcVar.s);
                    return;
                }
                return;
        }
    }
}
