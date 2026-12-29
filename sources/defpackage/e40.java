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
        h8a h8aVar;
        i63 i63Var;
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
                pd2 pd2Var = (pd2) obj;
                pd2Var.fc = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd2Var.invalidate();
                if (z && pd2Var.getParent() != null) {
                    ((View) pd2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                c73 c73Var = (c73) obj;
                c73Var.y = null;
                c73Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c73Var.k();
                c73Var.l();
                c73Var.n.setCustomEmojiEnterProgress(Utilities.i(c73Var.j, 1.0f, 0.0f));
                c73Var.a.invalidate();
                c73Var.m.invalidateOutline();
                if (c73Var.x) {
                    c73Var.j(z, c73Var.j);
                    return;
                }
                return;
            case 4:
                s56 s56Var = (s56) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s56Var.e = floatValue3;
                if (!z) {
                    s56Var.c.setAlpha(1.0f - floatValue3);
                }
                s56Var.b.invalidate();
                return;
            case 5:
                za7 za7Var = (za7) obj;
                za7Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                za7Var.invalidate();
                if (z) {
                    za7Var.requestLayout();
                    return;
                }
                return;
            case 6:
                be7 be7Var = (be7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                be7Var.H = floatValue4;
                be7Var.K.setAlpha(floatValue4);
                be7Var.N.setAlpha(be7Var.H);
                if (!z && (viewGroup = be7Var.c0) != null) {
                    viewGroup.setAlpha(be7Var.H);
                }
                be7Var.I.invalidate();
                be7Var.J.invalidate();
                return;
            case 7:
                o78 o78Var = (o78) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o78Var.e = floatValue5;
                if (!z) {
                    o78Var.c.setAlpha(1.0f - floatValue5);
                }
                o78Var.b.invalidate();
                return;
            case 8:
                i8a i8aVar = (i8a) obj;
                i8aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8aVar.b.invalidate();
                i8aVar.c.invalidate();
                if (i8aVar.W) {
                    i8aVar.R.invalidate();
                }
                i8aVar.e();
                TextView textView = i8aVar.H;
                if (textView != null) {
                    textView.setAlpha(i8aVar.s);
                }
                if (!i8aVar.W && (h8aVar = i8aVar.R) != null && h8aVar.getSeekBarWaveform() != null) {
                    z8a seekBarWaveform = i8aVar.R.getSeekBarWaveform();
                    if (z) {
                        i63Var = i63.g;
                    } else {
                        i63Var = i63.i;
                    }
                    seekBarWaveform.L = i63Var.getInterpolation(Utilities.i(i8aVar.s * 1.25f, 1.0f, 0.0f));
                    pd2 pd2Var2 = seekBarWaveform.n;
                    if (pd2Var2 != null) {
                        pd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                xhb xhbVar = (xhb) obj;
                xhbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xhbVar.invalidate();
                if (z) {
                    xhbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                zje zjeVar = (zje) obj;
                zjeVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jke jkeVar = zjeVar.C;
                if (jkeVar != null) {
                    jkeVar.invalidate();
                }
                fke fkeVar = zjeVar.W;
                if (fkeVar != null && ((pd2) fkeVar).getCurrentMessagesGroup() == null && z) {
                    ((pd2) zjeVar.W).setSelectedBackgroundProgress(1.0f - zjeVar.U);
                    return;
                }
                return;
            default:
                hnf hnfVar = (hnf) obj;
                TextView[] textViewArr = hnfVar.h;
                hnfVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hnfVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - hnfVar.s);
                    textViewArr[0].setScaleX(1.0f - hnfVar.s);
                    textViewArr[0].setScaleY(1.0f - hnfVar.s);
                    textViewArr[1].setAlpha(hnfVar.s);
                    textViewArr[1].setScaleX(hnfVar.s);
                    textViewArr[1].setScaleY(hnfVar.s);
                    return;
                }
                return;
        }
    }
}
