package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class u30 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public u30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        yea yeaVar;
        i83 i83Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                xf0 xf0Var = (xf0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf0Var.setScaleX(floatValue);
                xf0Var.setScaleY(floatValue);
                if (!z) {
                    xf0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                id0 id0Var = (id0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                id0Var.w0(false, floatValue2);
                if (z) {
                    zc0 zc0Var = id0Var.a;
                    zc0Var.x = floatValue2;
                    zc0Var.invalidate();
                    return;
                }
                return;
            case 2:
                bf2 bf2Var = (bf2) obj;
                bf2Var.Rb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf2Var.invalidate();
                if (z && bf2Var.getParent() != null) {
                    ((View) bf2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                c93 c93Var = (c93) obj;
                c93Var.y = null;
                c93Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c93Var.k();
                c93Var.l();
                c93Var.n.setCustomEmojiEnterProgress(Utilities.i(c93Var.j, 1.0f, 0.0f));
                c93Var.a.invalidate();
                c93Var.m.invalidateOutline();
                if (c93Var.x) {
                    c93Var.j(z, c93Var.j);
                    return;
                }
                return;
            case 4:
                pa6 pa6Var = (pa6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pa6Var.e = floatValue3;
                if (!z) {
                    pa6Var.c.setAlpha(1.0f - floatValue3);
                }
                pa6Var.b.invalidate();
                return;
            case 5:
                of7 of7Var = (of7) obj;
                of7Var.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of7Var.invalidate();
                if (z) {
                    of7Var.requestLayout();
                    return;
                }
                return;
            case 6:
                ui7 ui7Var = (ui7) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ui7Var.H = floatValue4;
                ui7Var.K.setAlpha(floatValue4);
                ui7Var.N.setAlpha(ui7Var.H);
                if (!z && (viewGroup = ui7Var.c0) != null) {
                    viewGroup.setAlpha(ui7Var.H);
                }
                ui7Var.I.invalidate();
                ui7Var.J.invalidate();
                return;
            case 7:
                gc8 gc8Var = (gc8) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gc8Var.e = floatValue5;
                if (!z) {
                    gc8Var.c.setAlpha(1.0f - floatValue5);
                }
                gc8Var.b.invalidate();
                return;
            case 8:
                zea zeaVar = (zea) obj;
                zeaVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zeaVar.b.invalidate();
                zeaVar.c.invalidate();
                if (zeaVar.W) {
                    zeaVar.R.invalidate();
                }
                zeaVar.e();
                TextView textView = zeaVar.H;
                if (textView != null) {
                    textView.setAlpha(zeaVar.s);
                }
                if (!zeaVar.W && (yeaVar = zeaVar.R) != null && yeaVar.getSeekBarWaveform() != null) {
                    qfa seekBarWaveform = zeaVar.R.getSeekBarWaveform();
                    if (z) {
                        i83Var = i83.g;
                    } else {
                        i83Var = i83.i;
                    }
                    seekBarWaveform.L = i83Var.getInterpolation(Utilities.i(zeaVar.s * 1.25f, 1.0f, 0.0f));
                    bf2 bf2Var2 = seekBarWaveform.n;
                    if (bf2Var2 != null) {
                        bf2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                spb spbVar = (spb) obj;
                spbVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                spbVar.invalidate();
                if (z) {
                    spbVar.requestLayout();
                    return;
                }
                return;
            case 10:
                l4c l4cVar = (l4c) obj;
                l4cVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4c v4cVar = l4cVar.C;
                if (v4cVar != null) {
                    v4cVar.invalidate();
                }
                r4c r4cVar = l4cVar.W;
                if (r4cVar != null && ((bf2) r4cVar).getCurrentMessagesGroup() == null && z) {
                    ((bf2) l4cVar.W).setSelectedBackgroundProgress(1.0f - l4cVar.U);
                    return;
                }
                return;
            default:
                h7d h7dVar = (h7d) obj;
                TextView[] textViewArr = h7dVar.h;
                h7dVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h7dVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - h7dVar.s);
                    textViewArr[0].setScaleX(1.0f - h7dVar.s);
                    textViewArr[0].setScaleY(1.0f - h7dVar.s);
                    textViewArr[1].setAlpha(h7dVar.s);
                    textViewArr[1].setScaleX(h7dVar.s);
                    textViewArr[1].setScaleY(h7dVar.s);
                    return;
                }
                return;
        }
    }
}
