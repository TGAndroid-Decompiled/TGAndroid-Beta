package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class jl4 extends ve3 {
    @Override
    public final void D(bh9 bh9Var) {
        View view = bh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(bh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, bh9Var, animate, view, (byte) 3)).start();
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
    public final void p(bh9 bh9Var) {
        super.p(bh9Var);
        View view = bh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
