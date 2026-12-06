package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;
public final class ead implements ValueAnimator.AnimatorUpdateListener {
    public final kad a;
    public final zad b;
    public final zad c;
    public final int d;
    public final View e;

    public ead(kad kadVar, zad zadVar, zad zadVar2, int i, View view) {
        this.a = kadVar;
        this.b = zadVar;
        this.c = zadVar2;
        this.d = i;
        this.e = view;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        pad ladVar;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        kad kadVar = this.a;
        jad jadVar = kadVar.a;
        jadVar.d(animatedFraction);
        float b = jadVar.b();
        PathInterpolator pathInterpolator = gad.e;
        int i = Build.VERSION.SDK_INT;
        zad zadVar = this.b;
        if (i >= 34) {
            ladVar = new oad(zadVar);
        } else if (i >= 30) {
            ladVar = new nad(zadVar);
        } else if (i >= 29) {
            ladVar = new mad(zadVar);
        } else {
            ladVar = new lad(zadVar);
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            wad wadVar = zadVar.a;
            if (i3 == 0) {
                ladVar.c(i2, wadVar.f(i2));
            } else {
                uu5 f = wadVar.f(i2);
                uu5 f2 = this.c.a.f(i2);
                float f3 = 1.0f - b;
                ladVar.c(i2, zad.e(f, (int) (((f.a - f2.a) * f3) + 0.5d), (int) (((f.b - f2.b) * f3) + 0.5d), (int) (((f.c - f2.c) * f3) + 0.5d), (int) (((f.d - f2.d) * f3) + 0.5d)));
            }
        }
        gad.g(this.e, ladVar.b(), Collections.singletonList(kadVar));
    }
}
