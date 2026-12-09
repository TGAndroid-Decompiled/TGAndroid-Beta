package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class l8b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final m8b e;

    public l8b(m8b m8bVar, int i, int i2, int i3, int i4) {
        this.e = m8bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = vo2.f(1.0f, this.a, this.b);
        m8b m8bVar = this.e;
        m8bVar.r = f;
        m8bVar.s = vo2.f(1.0f, this.c, this.d);
        m8bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{m8bVar.r, m8bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        m8bVar.invalidate();
    }
}
