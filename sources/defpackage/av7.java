package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
public final class av7 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final LinearLayout a;
    public final int[] b;
    public final int c;
    public final int d;
    public final ValueAnimator[] e;
    public final float[] f;
    public final g16 h;

    public av7(LinearLayout linearLayout, int[] iArr, int i, int i2, ValueAnimator[] valueAnimatorArr, float[] fArr, g16 g16Var) {
        this.a = linearLayout;
        this.b = iArr;
        this.c = i;
        this.d = i2;
        this.e = valueAnimatorArr;
        this.f = fArr;
        this.h = g16Var;
    }

    @Override
    public final void onGlobalLayout() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.av7.onGlobalLayout():void");
    }
}
