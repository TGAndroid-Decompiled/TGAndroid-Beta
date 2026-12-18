package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class h16 extends AnimatorListenerAdapter {
    public final jw8 a;
    public final float b;
    public final v21 c;
    public final boolean d;
    public final hq9 e;
    public final i16 f;

    public h16(i16 i16Var, jw8 jw8Var, float f, v21 v21Var, boolean z, hq9 hq9Var) {
        this.f = i16Var;
        this.a = jw8Var;
        this.b = f;
        this.c = v21Var;
        this.d = z;
        this.e = hq9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int currentColor;
        mq9 mq9Var;
        i16 i16Var = this.f;
        i16Var.x = null;
        tg8 tg8Var = new tg8(new jw8[]{this.a});
        nq9 nq9Var = i16Var.a;
        tg8Var.c = nq9Var.getCurrentColor();
        tg8Var.d = this.b * 1.0f;
        v21 v21Var = this.c;
        tg8Var.e = v21Var;
        v21Var.getClass();
        if (v21Var instanceof r21) {
            currentColor = -1;
        } else {
            currentColor = nq9Var.getCurrentColor();
        }
        sc8 painting = nq9Var.getPainting();
        boolean z = this.d;
        painting.c(tg8Var, currentColor, z, null);
        if (z && (mq9Var = nq9Var.a) != null) {
            mq9Var.p0();
        }
        hq9 hq9Var = this.e;
        if (hq9Var != null) {
            hq9Var.run();
        }
    }
}
