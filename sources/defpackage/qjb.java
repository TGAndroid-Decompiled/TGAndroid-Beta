package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class qjb extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final rjb e;

    public qjb(rjb rjbVar, int i, int i2, int i3, int i4) {
        this.e = rjbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = or2.f(1.0f, this.a, this.b);
        rjb rjbVar = this.e;
        rjbVar.r = f;
        rjbVar.s = or2.f(1.0f, this.c, this.d);
        rjbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{rjbVar.r, rjbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        rjbVar.invalidate();
    }
}
