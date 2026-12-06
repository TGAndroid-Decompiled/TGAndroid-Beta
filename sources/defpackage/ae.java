package defpackage;

import android.view.animation.Animation;
public final class ae implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public ae(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ce) obj).w1.setAlpha(0.0f);
                return;
            case 1:
                ((np4) obj).f.post(new sk4(this, (byte) 6));
                return;
            default:
                k07 k07Var = ((i07) obj).x;
                k07Var.P = false;
                k07Var.o();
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
                np4 np4Var = (np4) obj;
                np4Var.i.setEnabled(false);
                np4Var.g.setVisibility(0);
                np4Var.h.setVisibility(0);
                return;
            default:
                ((i07) obj).x.P = true;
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
