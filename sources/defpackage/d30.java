package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class d30 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final boolean b;
    public final Object c;

    public d30(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ViewGroup viewGroup;
        c1a c1aVar;
        r53 r53Var;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                df0 df0Var = (df0) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                df0Var.setScaleX(floatValue);
                df0Var.setScaleY(floatValue);
                if (!z) {
                    df0Var.setAlpha(valueAnimator.getAnimatedFraction());
                    return;
                }
                return;
            case 1:
                oc0 oc0Var = (oc0) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oc0Var.n0(false, floatValue2);
                if (z) {
                    fc0 fc0Var = oc0Var.a;
                    fc0Var.x = floatValue2;
                    fc0Var.invalidate();
                    return;
                }
                return;
            case 2:
                bd2 bd2Var = (bd2) obj;
                bd2Var.Fb = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd2Var.invalidate();
                if (z && bd2Var.getParent() != null) {
                    ((View) bd2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 3:
                l63 l63Var = (l63) obj;
                l63Var.y = null;
                l63Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l63Var.k();
                l63Var.l();
                l63Var.n.setCustomEmojiEnterProgress(Utilities.i(l63Var.j, 1.0f, 0.0f));
                l63Var.a.invalidate();
                l63Var.m.invalidateOutline();
                if (l63Var.x) {
                    l63Var.j(z, l63Var.j);
                    return;
                }
                return;
            case 4:
                r06 r06Var = (r06) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r06Var.e = floatValue3;
                if (!z) {
                    r06Var.c.setAlpha(1.0f - floatValue3);
                }
                r06Var.b.invalidate();
                return;
            case 5:
                o57 o57Var = (o57) obj;
                o57Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o57Var.invalidate();
                if (z) {
                    o57Var.requestLayout();
                    return;
                }
                return;
            case 6:
                r87 r87Var = (r87) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r87Var.E = floatValue4;
                r87Var.H.setAlpha(floatValue4);
                r87Var.K.setAlpha(r87Var.E);
                if (!z && (viewGroup = r87Var.Z) != null) {
                    viewGroup.setAlpha(r87Var.E);
                }
                r87Var.F.invalidate();
                r87Var.G.invalidate();
                return;
            case 7:
                kz7 kz7Var = (kz7) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kz7Var.e = floatValue5;
                if (!z) {
                    kz7Var.c.setAlpha(1.0f - floatValue5);
                }
                kz7Var.b.invalidate();
                return;
            case 8:
                d1a d1aVar = (d1a) obj;
                d1aVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1aVar.b.invalidate();
                d1aVar.c.invalidate();
                if (d1aVar.T) {
                    d1aVar.O.invalidate();
                }
                d1aVar.e();
                TextView textView = d1aVar.E;
                if (textView != null) {
                    textView.setAlpha(d1aVar.s);
                }
                if (!d1aVar.T && (c1aVar = d1aVar.O) != null && c1aVar.getSeekBarWaveform() != null) {
                    q1a seekBarWaveform = d1aVar.O.getSeekBarWaveform();
                    if (z) {
                        r53Var = r53.g;
                    } else {
                        r53Var = r53.i;
                    }
                    seekBarWaveform.L = r53Var.getInterpolation(Utilities.i(d1aVar.s * 1.25f, 1.0f, 0.0f));
                    bd2 bd2Var2 = seekBarWaveform.n;
                    if (bd2Var2 != null) {
                        bd2Var2.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                rab rabVar = (rab) obj;
                rabVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rabVar.invalidate();
                if (z) {
                    rabVar.requestLayout();
                    return;
                }
                return;
            case 10:
                dpb dpbVar = (dpb) obj;
                dpbVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                npb npbVar = dpbVar.C;
                if (npbVar != null) {
                    npbVar.invalidate();
                }
                jpb jpbVar = dpbVar.W;
                if (jpbVar != null && ((bd2) jpbVar).getCurrentMessagesGroup() == null && z) {
                    ((bd2) dpbVar.W).setSelectedBackgroundProgress(1.0f - dpbVar.U);
                    return;
                }
                return;
            default:
                npc npcVar = (npc) obj;
                TextView[] textViewArr = npcVar.h;
                npcVar.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                npcVar.invalidate();
                if (z) {
                    textViewArr[0].setAlpha(1.0f - npcVar.s);
                    textViewArr[0].setScaleX(1.0f - npcVar.s);
                    textViewArr[0].setScaleY(1.0f - npcVar.s);
                    textViewArr[1].setAlpha(npcVar.s);
                    textViewArr[1].setScaleX(npcVar.s);
                    textViewArr[1].setScaleY(npcVar.s);
                    return;
                }
                return;
        }
    }
}
