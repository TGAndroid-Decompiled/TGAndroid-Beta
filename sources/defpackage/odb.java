package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
public final class odb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public odb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pdb pdbVar = (pdb) obj2;
                w85[] w85VarArr = (w85[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                for (int i = 0; i < w85VarArr.length; i++) {
                    pdbVar.c[i] = (pdbVar.d[i] * floatValue) + ((1.0f - floatValue) * pdbVar.e[i]);
                }
                pdbVar.invalidate();
                return;
            case 1:
                xnb xnbVar = (xnb) obj2;
                xnbVar.getClass();
                ((wnb) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xnbVar.i();
                return;
            case 2:
                ((View) ((wad) ((dk9) obj2).b).d.getParent()).invalidate();
                return;
            case 3:
                View view = (View) obj2;
                View view2 = (View) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f = 1.0f - floatValue2;
                view.setTranslationY(bm.M(8.0f) * f);
                view.setAlpha(floatValue2);
                view2.setTranslationY((-bm.M(6.0f)) * floatValue2);
                view2.setAlpha(f);
                return;
            case 4:
                ovc ovcVar = (ovc) obj2;
                bsc bscVar = (bsc) obj;
                bscVar.h = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                bscVar.c();
                int i2 = bscVar.h;
                if (((i2 >= 0 && i2 <= 2) || (i2 >= 180 && i2 <= 182)) && ovcVar.S) {
                    ovcVar.R.pause();
                    AnimatorSet animatorSet = ovcVar.Q;
                    if (animatorSet != null) {
                        animatorSet.pause();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((swc) obj2).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((q97) obj).invalidate();
                return;
            default:
                zwc zwcVar = (zwc) obj2;
                int i3 = zwcVar.e;
                zwcVar.g = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zwcVar.c - i3)) + i3);
                int i4 = zwcVar.f;
                zwcVar.h = (int) ((((Float) valueAnimator.getAnimatedValue()).floatValue() * (zwcVar.d - i4)) + i4);
                ((kvc) obj).invalidate();
                return;
        }
    }
}
