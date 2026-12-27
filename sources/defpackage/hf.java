package defpackage;

import android.view.animation.Animation;
public final class hf implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public hf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kf) obj).r1.setAlpha(0.0f);
                return;
            case 1:
                ((zu4) obj).f.post(new bp4(this, (byte) 9));
                return;
            default:
                z87 z87Var = ((x87) obj).x;
                z87Var.S = false;
                z87Var.o();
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
                zu4 zu4Var = (zu4) obj;
                zu4Var.i.setEnabled(false);
                zu4Var.g.setVisibility(0);
                zu4Var.h.setVisibility(0);
                return;
            default:
                ((x87) obj).x.S = true;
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
