package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class v40 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public v40(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        oga ogaVar;
        m93 m93Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yg0 yg0Var = (yg0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yg0Var.setScaleX(floatValue);
                yg0Var.setScaleY(floatValue);
                if (!z) {
                    yg0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                ie0 ie0Var = (ie0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ie0Var.x0(false, floatValue2);
                if (z) {
                    zd0 zd0Var = ie0Var.a;
                    zd0Var.x = floatValue2;
                    zd0Var.invalidate();
                    return;
                }
                return;
            case 2:
                eg2 eg2Var = (eg2) obj;
                eg2Var.Rb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg2Var.invalidate();
                if (z && eg2Var.getParent() != null) {
                    ((View) eg2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                ga3 ga3Var = (ga3) obj;
                ga3Var.y = null;
                ga3Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ga3Var.k();
                ga3Var.l();
                ga3Var.n.setCustomEmojiEnterProgress(Utilities.i(ga3Var.j, 1.0f, 0.0f));
                ga3Var.a.invalidate();
                ga3Var.m.invalidateOutline();
                if (ga3Var.x) {
                    ga3Var.j(z, ga3Var.j);
                    return;
                }
                return;
            case 4:
                xb6 xb6Var = (xb6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xb6Var.e = floatValue3;
                if (!z) {
                    xb6Var.c.setAlpha(1.0f - floatValue3);
                }
                xb6Var.b.invalidate();
                return;
            case 5:
                bh7 bh7Var = (bh7) obj;
                bh7Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bh7Var.invalidate();
                if (z) {
                    bh7Var.requestLayout();
                    return;
                }
                return;
            case 6:
                fk7 fk7Var = (fk7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fk7Var.H = floatValue4;
                fk7Var.K.setAlpha(floatValue4);
                fk7Var.N.setAlpha(fk7Var.H);
                if (!z && (viewGroup = fk7Var.c0) != null) {
                    viewGroup.setAlpha(fk7Var.H);
                }
                fk7Var.I.invalidate();
                fk7Var.J.invalidate();
                return;
            case 7:
                vd8 vd8Var = (vd8) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd8Var.e = floatValue5;
                if (!z) {
                    vd8Var.c.setAlpha(1.0f - floatValue5);
                }
                vd8Var.b.invalidate();
                return;
            case 8:
                pga pgaVar = (pga) obj;
                pgaVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pgaVar.b.invalidate();
                pgaVar.c.invalidate();
                if (pgaVar.W) {
                    pgaVar.R.invalidate();
                }
                pgaVar.e();
                TextView textView = pgaVar.H;
                if (textView != null) {
                    textView.setAlpha(pgaVar.s);
                }
                if (!pgaVar.W && (ogaVar = pgaVar.R) != null && ogaVar.getSeekBarWaveform() != null) {
                    gha seekBarWaveform = pgaVar.R.getSeekBarWaveform();
                    if (z) {
                        m93Var = m93.g;
                    } else {
                        m93Var = m93.i;
                    }
                    seekBarWaveform.L = m93Var.getInterpolation(Utilities.i(pgaVar.s * 1.25f, 1.0f, 0.0f));
                    eg2 eg2Var2 = seekBarWaveform.n;
                    if (eg2Var2 != null) {
                        eg2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                trb trbVar = (trb) obj;
                trbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                trbVar.invalidate();
                if (z) {
                    trbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                n6c n6cVar = (n6c) obj;
                n6cVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x6c x6cVar = n6cVar.C;
                if (x6cVar != null) {
                    x6cVar.invalidate();
                }
                t6c t6cVar = n6cVar.W;
                if (t6cVar != null && ((eg2) t6cVar).getCurrentMessagesGroup() == null && z) {
                    ((eg2) n6cVar.W).setSelectedBackgroundProgress(1.0f - n6cVar.U);
                    return;
                }
                return;
            default:
                u9d u9dVar = (u9d) obj;
                TextView[] textViewArr = u9dVar.h;
                u9dVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u9dVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - u9dVar.s);
                    textViewArr[0].setScaleX(1.0f - u9dVar.s);
                    textViewArr[0].setScaleY(1.0f - u9dVar.s);
                    textViewArr[1].setAlpha(u9dVar.s);
                    textViewArr[1].setScaleX(u9dVar.s);
                    textViewArr[1].setScaleY(u9dVar.s);
                    return;
                }
                return;
        }
    }
}
