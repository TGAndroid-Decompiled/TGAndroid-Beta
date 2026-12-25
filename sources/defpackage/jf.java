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
                ((dv4) obj).f.post(new yo4(this, (byte) 11));
                return;
            default:
                r87 r87Var = ((p87) obj).x;
                r87Var.S = false;
                r87Var.o();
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
                dv4 dv4Var = (dv4) obj;
                dv4Var.i.setEnabled(false);
                dv4Var.g.setVisibility(0);
                dv4Var.h.setVisibility(0);
                return;
            default:
                ((p87) obj).x.S = true;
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
