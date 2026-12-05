package defpackage;

import android.view.animation.Animation;
public final class ud implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public ud(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wd) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((lp4) obj).f.post(new qk4(this, (byte) 6));
                return;
            default:
                e07 e07Var = ((c07) obj).x;
                e07Var.P = false;
                e07Var.o();
                return;
        }
    }

    @Override
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override
    public final void onAnimationStart(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return;
            case 1:
                lp4 lp4Var = (lp4) obj;
                lp4Var.i.setEnabled(false);
                lp4Var.g.setVisibility(0);
                lp4Var.h.setVisibility(0);
                return;
            default:
                ((c07) obj).x.P = true;
                return;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
