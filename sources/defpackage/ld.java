package defpackage;

import android.view.animation.Animation;
public final class ld implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public ld(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nd) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((io4) obj).f.post(new lj4(this, (byte) 6));
                return;
            default:
                zy6 zy6Var = ((xy6) obj).x;
                zy6Var.P = false;
                zy6Var.o();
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
                io4 io4Var = (io4) obj;
                io4Var.i.setEnabled(false);
                io4Var.g.setVisibility(0);
                io4Var.h.setVisibility(0);
                return;
            default:
                ((xy6) obj).x.P = true;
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
