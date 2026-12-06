package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class tk4 extends ee3 {
    @Override
    public final void D(ef9 ef9Var) {
        View view = ef9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ef9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new g22(this, ef9Var, animate, view, (byte) 3)).start();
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
    public final void p(ef9 ef9Var) {
        super.p(ef9Var);
        View view = ef9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
