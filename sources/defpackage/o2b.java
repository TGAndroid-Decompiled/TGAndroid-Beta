package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class o2b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final p2b e;

    public o2b(p2b p2bVar, int i, int i2, int i3, int i4) {
        this.e = p2bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = en2.f(1.0f, this.a, this.b);
        p2b p2bVar = this.e;
        p2bVar.r = f;
        p2bVar.s = en2.f(1.0f, this.c, this.d);
        p2bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{p2bVar.r, p2bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        p2bVar.invalidate();
    }
}
