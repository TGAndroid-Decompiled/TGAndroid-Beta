package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class pad implements ValueAnimator.AnimatorUpdateListener {
    public final vad a;
    public final kbd b;
    public final kbd c;
    public final int d;
    public final View e;

    public pad(vad vadVar, kbd kbdVar, kbd kbdVar2, int i, View view) {
        this.a = vadVar;
        this.b = kbdVar;
        this.c = kbdVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        abd wadVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        vad vadVar = this.a;
        uad uadVar = vadVar.a;
        uadVar.d(animatedFraction);
        float b = uadVar.b();
        PathInterpolator pathInterpolator = rad.e;
        int i = Build.VERSION.SDK_INT;
        kbd kbdVar = this.b;
        if (i >= 34) {
            wadVar = new zad(kbdVar);
        } else if (i >= 30) {
            wadVar = new yad(kbdVar);
        } else if (i >= 29) {
            wadVar = new xad(kbdVar);
        } else {
            wadVar = new wad(kbdVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            hbd hbdVar = kbdVar.a;
            if (i3 == 0) {
                wadVar.c(i2, hbdVar.f(i2));
            } else {
                xv5 f = hbdVar.f(i2);
                xv5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                wadVar.c(i2, kbd.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        rad.g(this.e, wadVar.b(), Collections.singletonList(vadVar));
    }
}
