package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class jjb extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final kjb e;

    public jjb(kjb kjbVar, int i, int i2, int i3, int i4) {
        this.e = kjbVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = gr2.f(1.0f, this.a, this.b);
        kjb kjbVar = this.e;
        kjbVar.r = f;
        kjbVar.s = gr2.f(1.0f, this.c, this.d);
        kjbVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{kjbVar.r, kjbVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        kjbVar.invalidate();
    }
}
