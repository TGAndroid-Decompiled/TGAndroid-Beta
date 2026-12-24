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
        d9a d9aVar;
        a73 a73Var;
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
                u73 u73Var = (u73) obj;
                u73Var.y = null;
                u73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u73Var.k();
                u73Var.l();
                u73Var.n.setCustomEmojiEnterProgress(Utilities.i(u73Var.j, 1.0f, 0.0f));
                u73Var.a.invalidate();
                u73Var.m.invalidateOutline();
                if (u73Var.x) {
                    u73Var.j(z, u73Var.j);
                    return;
                }
                return;
            case 4:
                w56 w56Var = (w56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w56Var.e = floatValue3;
                if (!z) {
                    w56Var.c.setAlpha(1.0f - floatValue3);
                }
                w56Var.b.invalidate();
                return;
            case 5:
                ab7 ab7Var = (ab7) obj;
                ab7Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ab7Var.invalidate();
                if (z) {
                    ab7Var.requestLayout();
                    return;
                }
                return;
            case 6:
                fe7 fe7Var = (fe7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe7Var.E = floatValue4;
                fe7Var.H.setAlpha(floatValue4);
                fe7Var.K.setAlpha(fe7Var.E);
                if (!z && (viewGroup = fe7Var.Z) != null) {
                    viewGroup.setAlpha(fe7Var.E);
                }
                fe7Var.F.invalidate();
                fe7Var.G.invalidate();
                return;
            case 7:
                j78 j78Var = (j78) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j78Var.e = floatValue5;
                if (!z) {
                    j78Var.c.setAlpha(1.0f - floatValue5);
                }
                j78Var.b.invalidate();
                return;
            case 8:
                e9a e9aVar = (e9a) obj;
                e9aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e9aVar.b.invalidate();
                e9aVar.c.invalidate();
                if (e9aVar.T) {
                    e9aVar.O.invalidate();
                }
                e9aVar.e();
                TextView textView = e9aVar.E;
                if (textView != null) {
                    textView.setAlpha(e9aVar.s);
                }
                if (!e9aVar.T && (d9aVar = e9aVar.O) != null && d9aVar.getSeekBarWaveform() != null) {
                    t9a seekBarWaveform = e9aVar.O.getSeekBarWaveform();
                    if (z) {
                        a73Var = a73.g;
                    } else {
                        a73Var = a73.i;
                    }
                    seekBarWaveform.L = a73Var.getInterpolation(Utilities.i(e9aVar.s * 1.25f, 1.0f, 0.0f));
                    yd2 yd2Var2 = seekBarWaveform.n;
                    if (yd2Var2 != null) {
                        yd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                zjb zjbVar = (zjb) obj;
                zjbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zjbVar.invalidate();
                if (z) {
                    zjbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                ryb rybVar = (ryb) obj;
                rybVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bzb bzbVar = rybVar.C;
                if (bzbVar != null) {
                    bzbVar.invalidate();
                }
                xyb xybVar = rybVar.W;
                if (xybVar != null && ((yd2) xybVar).getCurrentMessagesGroup() == null && z) {
                    ((yd2) rybVar.W).setSelectedBackgroundProgress(1.0f - rybVar.U);
                    return;
                }
                return;
            default:
                f0d f0dVar = (f0d) obj;
                TextView[] textViewArr = f0dVar.h;
                f0dVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f0dVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - f0dVar.s);
                    textViewArr[0].setScaleX(1.0f - f0dVar.s);
                    textViewArr[0].setScaleY(1.0f - f0dVar.s);
                    textViewArr[1].setAlpha(f0dVar.s);
                    textViewArr[1].setScaleX(f0dVar.s);
                    textViewArr[1].setScaleY(f0dVar.s);
                    return;
                }
                return;
        }
    }
}
