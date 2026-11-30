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
                ((gn4) obj).f.post(new lm4(this, (byte) 3));
                return;
            default:
                ax6 ax6Var = ((yw6) obj).x;
                ax6Var.P = false;
                ax6Var.o();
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
                gn4 gn4Var = (gn4) obj;
                gn4Var.i.setEnabled(false);
                gn4Var.g.setVisibility(0);
                gn4Var.h.setVisibility(0);
                return;
            default:
                ((yw6) obj).x.P = true;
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
