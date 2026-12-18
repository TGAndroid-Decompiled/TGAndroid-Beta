package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class shb extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final thb e;

    public shb(thb thbVar, int i, int i2, int i3, int i4) {
        this.e = thbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = lq2.f(1.0f, this.a, this.b);
        thb thbVar = this.e;
        thbVar.r = f;
        thbVar.s = lq2.f(1.0f, this.c, this.d);
        thbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{thbVar.r, thbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        thbVar.invalidate();
    }
}
