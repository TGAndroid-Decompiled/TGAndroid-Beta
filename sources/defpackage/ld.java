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
                ((jo4) obj).f.post(new ql4(this, (byte) 4));
                return;
            default:
                az6 az6Var = ((yy6) obj).x;
                az6Var.P = false;
                az6Var.o();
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
                jo4 jo4Var = (jo4) obj;
                jo4Var.i.setEnabled(false);
                jo4Var.g.setVisibility(0);
                jo4Var.h.setVisibility(0);
                return;
            default:
                ((yy6) obj).x.P = true;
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
