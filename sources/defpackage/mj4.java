package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class mj4 extends fd3 {
    @Override
    public final void D(yc9 yc9Var) {
        View view = yc9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(yc9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new o12(this, yc9Var, animate, view, (byte) 3)).start();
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
    public final void p(yc9 yc9Var) {
        super.p(yc9Var);
        View view = yc9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
