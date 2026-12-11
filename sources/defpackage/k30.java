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
        y5a y5aVar;
        r63 r63Var;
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
                wc0Var.q0(false, floatValue2);
                if (z) {
                    nc0 nc0Var = wc0Var.a;
                    nc0Var.x = floatValue2;
                    nc0Var.invalidate();
                    return;
                }
                return;
            case 2:
                td2 td2Var = (td2) obj;
                td2Var.Hb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td2Var.invalidate();
                if (z && td2Var.getParent() != null) {
                    ((View) td2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                l73 l73Var = (l73) obj;
                l73Var.y = null;
                l73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l73Var.k();
                l73Var.l();
                l73Var.n.setCustomEmojiEnterProgress(Utilities.i(l73Var.j, 1.0f, 0.0f));
                l73Var.a.invalidate();
                l73Var.m.invalidateOutline();
                if (l73Var.x) {
                    l73Var.j(z, l73Var.j);
                    return;
                }
                return;
            case 4:
                j46 j46Var = (j46) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j46Var.e = floatValue3;
                if (!z) {
                    j46Var.c.setAlpha(1.0f - floatValue3);
                }
                j46Var.b.invalidate();
                return;
            case 5:
                x87 x87Var = (x87) obj;
                x87Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x87Var.invalidate();
                if (z) {
                    x87Var.requestLayout();
                    return;
                }
                return;
            case 6:
                dc7 dc7Var = (dc7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dc7Var.E = floatValue4;
                dc7Var.H.setAlpha(floatValue4);
                dc7Var.K.setAlpha(dc7Var.E);
                if (!z && (viewGroup = dc7Var.Z) != null) {
                    viewGroup.setAlpha(dc7Var.E);
                }
                dc7Var.F.invalidate();
                dc7Var.G.invalidate();
                return;
            case 7:
                k48 k48Var = (k48) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k48Var.e = floatValue5;
                if (!z) {
                    k48Var.c.setAlpha(1.0f - floatValue5);
                }
                k48Var.b.invalidate();
                return;
            case 8:
                z5a z5aVar = (z5a) obj;
                z5aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z5aVar.b.invalidate();
                z5aVar.c.invalidate();
                if (z5aVar.T) {
                    z5aVar.O.invalidate();
                }
                z5aVar.e();
                TextView textView = z5aVar.E;
                if (textView != null) {
                    textView.setAlpha(z5aVar.s);
                }
                if (!z5aVar.T && (y5aVar = z5aVar.O) != null && y5aVar.getSeekBarWaveform() != null) {
                    o6a seekBarWaveform = z5aVar.O.getSeekBarWaveform();
                    if (z) {
                        r63Var = r63.g;
                    } else {
                        r63Var = r63.i;
                    }
                    seekBarWaveform.L = r63Var.getInterpolation(Utilities.i(z5aVar.s * 1.25f, 1.0f, 0.0f));
                    td2 td2Var2 = seekBarWaveform.n;
                    if (td2Var2 != null) {
                        td2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                cgb cgbVar = (cgb) obj;
                cgbVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cgbVar.invalidate();
                if (z) {
                    cgbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                mub mubVar = (mub) obj;
                mubVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wub wubVar = mubVar.C;
                if (wubVar != null) {
                    wubVar.invalidate();
                }
                sub subVar = mubVar.W;
                if (subVar != null && ((td2) subVar).getCurrentMessagesGroup() == null && z) {
                    ((td2) mubVar.W).setSelectedBackgroundProgress(1.0f - mubVar.U);
                    return;
                }
                return;
            default:
                suc sucVar = (suc) obj;
                TextView[] textViewArr = sucVar.h;
                sucVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sucVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - sucVar.s);
                    textViewArr[0].setScaleX(1.0f - sucVar.s);
                    textViewArr[0].setScaleY(1.0f - sucVar.s);
                    textViewArr[1].setAlpha(sucVar.s);
                    textViewArr[1].setScaleX(sucVar.s);
                    textViewArr[1].setScaleY(sucVar.s);
                    return;
                }
                return;
        }
    }
}
