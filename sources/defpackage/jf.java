package defpackage;

import android.view.animation.Animation;
public final class jf implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public jf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((lf) obj).r1.setAlpha(0.0f);
                return;
            case 1:
                ((fv4) obj).f.post(new dp4(this, (byte) 10));
                return;
            default:
                g97 g97Var = ((e97) obj).x;
                g97Var.S = false;
                g97Var.o();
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
                fv4 fv4Var = (fv4) obj;
                fv4Var.i.setEnabled(false);
                fv4Var.g.setVisibility(0);
                fv4Var.h.setVisibility(0);
                return;
            default:
                ((e97) obj).x.S = true;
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
