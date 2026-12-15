package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class t9b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final u9b e;

    public t9b(u9b u9bVar, int i, int i2, int i3, int i4) {
        this.e = u9bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = hp2.f(1.0f, this.a, this.b);
        u9b u9bVar = this.e;
        u9bVar.r = f;
        u9bVar.s = hp2.f(1.0f, this.c, this.d);
        u9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{u9bVar.r, u9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        u9bVar.invalidate();
    }
}
