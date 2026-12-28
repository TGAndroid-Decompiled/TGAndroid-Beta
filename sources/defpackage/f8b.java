package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class f8b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final g8b e;

    public f8b(g8b g8bVar, int i, int i2, int i3, int i4) {
        this.e = g8bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = ro2.f(1.0f, this.a, this.b);
        g8b g8bVar = this.e;
        g8bVar.r = f;
        g8bVar.s = ro2.f(1.0f, this.c, this.d);
        g8bVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{g8bVar.r, g8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        g8bVar.invalidate();
    }
}
