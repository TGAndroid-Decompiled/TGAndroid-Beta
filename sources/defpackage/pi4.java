package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class pi4 extends lc3 {
    @Override
    public final void D(ub9 ub9Var) {
        View view = ub9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ub9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new eb2(this, ub9Var, animate, view)).start();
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
    public final void p(ub9 ub9Var) {
        super.p(ub9Var);
        View view = ub9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
