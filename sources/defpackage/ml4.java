package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ml4 extends ve3 {
    @Override
    public final void D(fh9 fh9Var) {
        View view = fh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(fh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, fh9Var, animate, view, (byte) 3)).start();
    }

    @Override
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override
    public final long L() {
        return 0L;
    }

    @Override
    public final long h() {
        return 220L;
    }

    @Override
    public final long j() {
        return 220L;
    }

    @Override
    public final void p(fh9 fh9Var) {
        super.p(fh9Var);
        View view = fh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
