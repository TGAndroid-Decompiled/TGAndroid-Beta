package defpackage;

import android.view.animation.Animation;
public final class ff implements Animation.AnimationListener {
    public final byte a;
    public final Object b;

    public ff(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((hf) obj).r1.setAlpha(0.0f);
                return;
            case 1:
                ((qo4) obj).f.post(new lj4(this, (byte) 8));
                return;
            default:
                lz6 lz6Var = ((jz6) obj).x;
                lz6Var.S = false;
                lz6Var.o();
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
                qo4 qo4Var = (qo4) obj;
                qo4Var.i.setEnabled(false);
                qo4Var.g.setVisibility(0);
                qo4Var.h.setVisibility(0);
                return;
            default:
                ((jz6) obj).x.S = true;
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
