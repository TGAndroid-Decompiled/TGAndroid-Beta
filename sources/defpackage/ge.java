package defpackage;

import android.view.animation.Animation;
public final class ge implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public ge(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ie) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((rp4) obj).f.post(new wk4(this, (byte) 6));
                return;
            default:
                d17 d17Var = ((b17) obj).x;
                d17Var.P = false;
                d17Var.o();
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
                rp4 rp4Var = (rp4) obj;
                rp4Var.i.setEnabled(false);
                rp4Var.g.setVisibility(0);
                rp4Var.h.setVisibility(0);
                return;
            default:
                ((b17) obj).x.P = true;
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
