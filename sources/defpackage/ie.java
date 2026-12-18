package defpackage;

import android.view.animation.Animation;
public final class ie implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public ie(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ke) obj).r1.setAlpha(0.0f);
                return;
            case 1:
                ((au4) obj).f.post(new cp4(this, (byte) 6));
                return;
            default:
                v77 v77Var = ((t77) obj).x;
                v77Var.S = false;
                v77Var.o();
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
                au4 au4Var = (au4) obj;
                au4Var.i.setEnabled(false);
                au4Var.g.setVisibility(0);
                au4Var.h.setVisibility(0);
                return;
            default:
                ((t77) obj).x.S = true;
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
