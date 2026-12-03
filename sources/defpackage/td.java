package defpackage;

import android.view.animation.Animation;
public final class td implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public td(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((bp4) obj).f.post(new ul4(this, (byte) 5));
                return;
            default:
                sz6 sz6Var = ((qz6) obj).x;
                sz6Var.P = false;
                sz6Var.o();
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
                bp4 bp4Var = (bp4) obj;
                bp4Var.i.setEnabled(false);
                bp4Var.g.setVisibility(0);
                bp4Var.h.setVisibility(0);
                return;
            default:
                ((qz6) obj).x.P = true;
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
