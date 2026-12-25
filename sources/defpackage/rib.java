package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.LinearGradient;
import android.graphics.Shader;
public final class rib extends AnimatorListenerAdapter {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final sib e;

    public rib(sib sibVar, int i, int i2, int i3, int i4) {
        this.e = sibVar;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int f = mr2.f(1.0f, this.a, this.b);
        sib sibVar = this.e;
        sibVar.r = f;
        sibVar.s = mr2.f(1.0f, this.c, this.d);
        sibVar.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{sibVar.r, sibVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        sibVar.invalidate();
    }
}
