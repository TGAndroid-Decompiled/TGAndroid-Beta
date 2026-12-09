package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class l30 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public l30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        g6a g6aVar;
        t63 t63Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                lf0 lf0Var = (lf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf0Var.setScaleX(floatValue);
                lf0Var.setScaleY(floatValue);
                if (!z) {
                    lf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                wc0 wc0Var = (wc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc0Var.n0(false, floatValue2);
                if (z) {
                    nc0 nc0Var = wc0Var.a;
                    nc0Var.x = floatValue2;
                    nc0Var.invalidate();
                    return;
                }
                return;
            case 2:
                vd2 vd2Var = (vd2) obj;
                vd2Var.Hb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd2Var.invalidate();
                if (z && vd2Var.getParent() != null) {
                    ((View) vd2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                n73 n73Var = (n73) obj;
                n73Var.y = null;
                n73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n73Var.k();
                n73Var.l();
                n73Var.n.setCustomEmojiEnterProgress(Utilities.i(n73Var.j, 1.0f, 0.0f));
                n73Var.a.invalidate();
                n73Var.m.invalidateOutline();
                if (n73Var.x) {
                    n73Var.j(z, n73Var.j);
                    return;
                }
                return;
            case 4:
                m46 m46Var = (m46) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m46Var.e = floatValue3;
                if (!z) {
                    m46Var.c.setAlpha(1.0f - floatValue3);
                }
                m46Var.b.invalidate();
                return;
            case 5:
                j97 j97Var = (j97) obj;
                j97Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j97Var.invalidate();
                if (z) {
                    j97Var.requestLayout();
                    return;
                }
                return;
            case 6:
                pc7 pc7Var = (pc7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pc7Var.E = floatValue4;
                pc7Var.H.setAlpha(floatValue4);
                pc7Var.K.setAlpha(pc7Var.E);
                if (!z && (viewGroup = pc7Var.Z) != null) {
                    viewGroup.setAlpha(pc7Var.E);
                }
                pc7Var.F.invalidate();
                pc7Var.G.invalidate();
                return;
            case 7:
                w48 w48Var = (w48) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w48Var.e = floatValue5;
                if (!z) {
                    w48Var.c.setAlpha(1.0f - floatValue5);
                }
                w48Var.b.invalidate();
                return;
            case 8:
                h6a h6aVar = (h6a) obj;
                h6aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h6aVar.b.invalidate();
                h6aVar.c.invalidate();
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
                }
                h6aVar.e();
                TextView textView = h6aVar.E;
                if (textView != null) {
                    textView.setAlpha(h6aVar.s);
                }
                if (!h6aVar.T && (g6aVar = h6aVar.O) != null && g6aVar.getSeekBarWaveform() != null) {
                    u6a seekBarWaveform = h6aVar.O.getSeekBarWaveform();
                    if (z) {
                        t63Var = t63.g;
                    } else {
                        t63Var = t63.i;
                    }
                    seekBarWaveform.L = t63Var.getInterpolation(Utilities.i(h6aVar.s * 1.25f, 1.0f, 0.0f));
                    vd2 vd2Var2 = seekBarWaveform.n;
                    if (vd2Var2 != null) {
                        vd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                hgb hgbVar = (hgb) obj;
                hgbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hgbVar.invalidate();
                if (z) {
                    hgbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                qub qubVar = (qub) obj;
                qubVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                avb avbVar = qubVar.C;
                if (avbVar != null) {
                    avbVar.invalidate();
                }
                wub wubVar = qubVar.W;
                if (wubVar != null && ((vd2) wubVar).getCurrentMessagesGroup() == null && z) {
                    ((vd2) qubVar.W).setSelectedBackgroundProgress(1.0f - qubVar.U);
                    return;
                }
                return;
            default:
                bvc bvcVar = (bvc) obj;
                TextView[] textViewArr = bvcVar.h;
                bvcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bvcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - bvcVar.s);
                    textViewArr[0].setScaleX(1.0f - bvcVar.s);
                    textViewArr[0].setScaleY(1.0f - bvcVar.s);
                    textViewArr[1].setAlpha(bvcVar.s);
                    textViewArr[1].setScaleX(bvcVar.s);
                    textViewArr[1].setScaleY(bvcVar.s);
                    return;
                }
                return;
        }
    }
}
