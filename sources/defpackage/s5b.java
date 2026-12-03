package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class s5b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final t5b e;

    public s5b(t5b t5bVar, int i, int i2, int i3, int i4) {
        this.e = t5bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = mo2.f(1.0f, this.a, this.b);
        t5b t5bVar = this.e;
        t5bVar.r = f;
        t5bVar.s = mo2.f(1.0f, this.c, this.d);
        t5bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{t5bVar.r, t5bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        t5bVar.invalidate();
    }
}
