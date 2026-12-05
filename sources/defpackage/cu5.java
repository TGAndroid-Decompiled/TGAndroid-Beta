package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cu5 extends AnimatorListenerAdapter {
    public final in8 a;
    public final float b;
    public final u11 c;
    public final boolean d;
    public final yg9 e;
    public final du5 f;

    public cu5(du5 du5Var, in8 in8Var, float f, u11 u11Var, boolean z, yg9 yg9Var) {
        this.f = du5Var;
        this.a = in8Var;
        this.b = f;
        this.c = u11Var;
        this.d = z;
        this.e = yg9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        dh9 dh9Var;
        du5 du5Var = this.f;
        du5Var.x = null;
        s78 s78Var = new s78(new in8[]{this.a});
        eh9 eh9Var = du5Var.a;
        s78Var.c = eh9Var.getCurrentColor();
        s78Var.d = this.b * 1.0f;
        u11 u11Var = this.c;
        s78Var.e = u11Var;
        u11Var.getClass();
        if (u11Var instanceof q11) {
            currentColor = -1;
        } else {
            currentColor = eh9Var.getCurrentColor();
        }
        u38 painting = eh9Var.getPainting();
        boolean z = this.d;
        painting.c(s78Var, currentColor, z, null);
        if (z && (dh9Var = eh9Var.a) != null) {
            dh9Var.K();
        }
        yg9 yg9Var = this.e;
        if (yg9Var != null) {
            yg9Var.run();
        }
    }
}
