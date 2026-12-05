package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class g7b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final h7b e;

    public g7b(h7b h7bVar, int i, int i2, int i3, int i4) {
        this.e = h7bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = mo2.f(1.0f, this.a, this.b);
        h7b h7bVar = this.e;
        h7bVar.r = f;
        h7bVar.s = mo2.f(1.0f, this.c, this.d);
        h7bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{h7bVar.r, h7bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        h7bVar.invalidate();
    }
}
