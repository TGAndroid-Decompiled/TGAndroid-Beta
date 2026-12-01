package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class v4b extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final w4b e;

    public v4b(w4b w4bVar, int i, int i2, int i3, int i4) {
        this.e = w4bVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = yn2.f(1.0f, this.a, this.b);
        w4b w4bVar = this.e;
        w4bVar.r = f;
        w4bVar.s = yn2.f(1.0f, this.c, this.d);
        w4bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{w4bVar.r, w4bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        w4bVar.invalidate();
    }
}
