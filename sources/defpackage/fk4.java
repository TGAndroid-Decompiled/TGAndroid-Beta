package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class fk4 extends yd3 {
    @Override
    public final void D(od9 od9Var) {
        View view = od9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(od9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new b22(this, od9Var, animate, view, (byte) 3)).start();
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
    public final void p(od9 od9Var) {
        super.p(od9Var);
        View view = od9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
