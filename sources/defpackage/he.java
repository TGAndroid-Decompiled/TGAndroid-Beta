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
                ((hq4) obj).f.post(new ll4(this, (byte) 6));
                return;
            default:
                b27 b27Var = ((z17) obj).x;
                b27Var.P = false;
                b27Var.o();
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
                hq4 hq4Var = (hq4) obj;
                hq4Var.i.setEnabled(false);
                hq4Var.g.setVisibility(0);
                hq4Var.h.setVisibility(0);
                return;
            default:
                ((z17) obj).x.P = true;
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
