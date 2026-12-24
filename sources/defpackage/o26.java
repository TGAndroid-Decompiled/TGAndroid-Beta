package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class o26 extends AnimatorListenerAdapter {
    public final wx8 a;
    public final float b;
    public final v31 c;
    public final boolean d;
    public final zr9 e;
    public final p26 f;

    public o26(p26 p26Var, wx8 wx8Var, float f, v31 v31Var, boolean z, zr9 zr9Var) {
        this.f = p26Var;
        this.a = wx8Var;
        this.b = f;
        this.c = v31Var;
        this.d = z;
        this.e = zr9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        es9 es9Var;
        p26 p26Var = this.f;
        p26Var.x = null;
        fi8 fi8Var = new fi8(new wx8[]{this.a});
        fs9 fs9Var = p26Var.a;
        fi8Var.c = fs9Var.getCurrentColor();
        fi8Var.d = this.b * 1.0f;
        v31 v31Var = this.c;
        fi8Var.e = v31Var;
        v31Var.getClass();
        if (v31Var instanceof r31) {
            currentColor = -1;
        } else {
            currentColor = fs9Var.getCurrentColor();
        }
        he8 painting = fs9Var.getPainting();
        boolean z = this.d;
        painting.c(fi8Var, currentColor, z, null);
        if (z && (es9Var = fs9Var.a) != null) {
            es9Var.j0();
        }
        zr9 zr9Var = this.e;
        if (zr9Var != null) {
            zr9Var.run();
        }
    }
}
