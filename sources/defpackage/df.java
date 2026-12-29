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
                ((cr4) obj).f.post(new al4(this, (byte) 11));
                return;
            default:
                i37 i37Var = ((g37) obj).x;
                i37Var.S = false;
                i37Var.o();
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
                cr4 cr4Var = (cr4) obj;
                cr4Var.i.setEnabled(false);
                cr4Var.g.setVisibility(0);
                cr4Var.h.setVisibility(0);
                return;
            default:
                ((g37) obj).x.S = true;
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
