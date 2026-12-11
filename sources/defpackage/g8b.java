package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class g8b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final h8b e;

    public g8b(h8b h8bVar, int i, int i2, int i3, int i4) {
        this.e = h8bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = vo2.f(1.0f, this.a, this.b);
        h8b h8bVar = this.e;
        h8bVar.r = f;
        h8bVar.s = vo2.f(1.0f, this.c, this.d);
        h8bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{h8bVar.r, h8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        h8bVar.invalidate();
    }
}
