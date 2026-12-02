package defpackage;

import android.view.animation.Animation;
public final class td implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public td(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((vd) obj).o1.setAlpha(0.0f);
                return;
            case 1:
                ((cp4) obj).f.post(new vl4(this, (byte) 5));
                return;
            default:
                tz6 tz6Var = ((rz6) obj).x;
                tz6Var.P = false;
                tz6Var.o();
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
                cp4 cp4Var = (cp4) obj;
                cp4Var.i.setEnabled(false);
                cp4Var.g.setVisibility(0);
                cp4Var.h.setVisibility(0);
                return;
            default:
                ((rz6) obj).x.P = true;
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
