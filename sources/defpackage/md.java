package defpackage;

import android.view.animation.Animation;
public final class md implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public md(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((od) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((ln4) obj).f.post(new qm4(this, (byte) 3));
                return;
            default:
                cy6 cy6Var = ((ay6) obj).x;
                cy6Var.P = false;
                cy6Var.o();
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
                ln4 ln4Var = (ln4) obj;
                ln4Var.i.setEnabled(false);
                ln4Var.g.setVisibility(0);
                ln4Var.h.setVisibility(0);
                return;
            default:
                ((ay6) obj).x.P = true;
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
