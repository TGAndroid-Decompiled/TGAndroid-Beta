package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class p7b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final q7b e;

    public p7b(q7b q7bVar, int i, int i2, int i3, int i4) {
        this.e = q7bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = qo2.f(1.0f, this.a, this.b);
        q7b q7bVar = this.e;
        q7bVar.r = f;
        q7bVar.s = qo2.f(1.0f, this.c, this.d);
        q7bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{q7bVar.r, q7bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        q7bVar.invalidate();
    }
}
