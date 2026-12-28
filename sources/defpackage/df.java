package defpackage;

import android.view.animation.Animation;
public final class df implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public df(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ff) obj).r1.setAlpha(0.0f);
                return;
            case 1:
                ((br4) obj).f.post(new zk4(this, (byte) 11));
                return;
            default:
                b27 b27Var = ((z17) obj).x;
                b27Var.S = false;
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
                br4 br4Var = (br4) obj;
                br4Var.i.setEnabled(false);
                br4Var.g.setVisibility(0);
                br4Var.h.setVisibility(0);
                return;
            default:
                ((z17) obj).x.S = true;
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
