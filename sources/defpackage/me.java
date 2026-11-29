package defpackage;

import android.view.animation.Animation;
public final class me implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public me(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((oe) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((mn4) obj).f.post(new qi4(this, (byte) 6));
                return;
            default:
                ux6 ux6Var = ((sx6) obj).x;
                ux6Var.P = false;
                ux6Var.o();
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
                mn4 mn4Var = (mn4) obj;
                mn4Var.i.setEnabled(false);
                mn4Var.g.setVisibility(0);
                mn4Var.h.setVisibility(0);
                return;
            default:
                ((sx6) obj).x.P = true;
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
