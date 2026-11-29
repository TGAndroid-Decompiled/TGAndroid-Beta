package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class ri4 extends hd3 {
    @Override
    public final void D(xa9 xa9Var) {
        View view = xa9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(xa9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new ac2(this, xa9Var, animate, view)).start();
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
    public final void p(xa9 xa9Var) {
        super.p(xa9Var);
        View view = xa9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
