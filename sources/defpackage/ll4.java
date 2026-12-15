package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ll4 extends ve3 {
    @Override
    public final void D(eh9 eh9Var) {
        View view = eh9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(eh9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, eh9Var, animate, view, (byte) 3)).start();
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
    public final void p(eh9 eh9Var) {
        super.p(eh9Var);
        View view = eh9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
