package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class mj4 extends fd3 {
    @Override
    public final void D(vc9 vc9Var) {
        View view = vc9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(vc9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new o12(this, vc9Var, animate, view, (byte) 3)).start();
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
    public final void p(vc9 vc9Var) {
        super.p(vc9Var);
        View view = vc9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
