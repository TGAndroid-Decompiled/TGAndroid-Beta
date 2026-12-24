package defpackage;

import android.animation.ValueAnimator;
import java.util.ArrayList;
public final class hob implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final fr b;
    public final int c;

    public hob(fr frVar, int i, byte b) {
        this.a = b;
        this.b = frVar;
        this.c = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.c;
        fr frVar = this.b;
        switch (b) {
            case 0:
                Float f = (Float) valueAnimator.getAnimatedValue();
                f.getClass();
                ((ArrayList) frVar.d).set(i, f);
                return;
            case 1:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                f2.getClass();
                ((ArrayList) frVar.e).set(i, f2);
                return;
            case 2:
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                f3.getClass();
                ((ArrayList) frVar.f).set(i, f3);
                return;
            case 3:
                Float f4 = (Float) valueAnimator.getAnimatedValue();
                f4.getClass();
                ((ArrayList) frVar.d).set(i, f4);
                return;
            case 4:
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                f5.getClass();
                ((ArrayList) frVar.e).set(i, f5);
                return;
            default:
                Float f6 = (Float) valueAnimator.getAnimatedValue();
                f6.getClass();
                ((ArrayList) frVar.f).set(i, f6);
                return;
        }
    }
}
