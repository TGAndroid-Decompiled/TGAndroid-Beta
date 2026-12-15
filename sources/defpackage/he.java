package defpackage;

import android.view.animation.Animation;
public final class he implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public he(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((je) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((eq4) obj).f.post(new il4(this, (byte) 6));
                return;
            default:
                x17 x17Var = ((v17) obj).x;
                x17Var.P = false;
                x17Var.o();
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
                eq4 eq4Var = (eq4) obj;
                eq4Var.i.setEnabled(false);
                eq4Var.g.setVisibility(0);
                eq4Var.h.setVisibility(0);
                return;
            default:
                ((v17) obj).x.P = true;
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
