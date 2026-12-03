package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class r5b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final s5b e;

    public r5b(s5b s5bVar, int i, int i2, int i3, int i4) {
        this.e = s5bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = lo2.f(1.0f, this.a, this.b);
        s5b s5bVar = this.e;
        s5bVar.r = f;
        s5bVar.s = lo2.f(1.0f, this.c, this.d);
        s5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{s5bVar.r, s5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        s5bVar.invalidate();
    }
}
