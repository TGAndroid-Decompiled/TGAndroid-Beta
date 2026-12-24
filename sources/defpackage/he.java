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
                ((gq4) obj).f.post(new mn4(this, (byte) 4));
                return;
            default:
                g37 g37Var = ((e37) obj).x;
                g37Var.P = false;
                g37Var.o();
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
                gq4 gq4Var = (gq4) obj;
                gq4Var.i.setEnabled(false);
                gq4Var.g.setVisibility(0);
                gq4Var.h.setVisibility(0);
                return;
            default:
                ((e37) obj).x.P = true;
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
