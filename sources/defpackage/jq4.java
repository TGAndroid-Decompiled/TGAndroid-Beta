package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class jq4 extends th3 {
    @Override
    public final void D(vp9 vp9Var) {
        View view = vp9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(vp9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new f42(this, vp9Var, animate, view, (byte) 3)).start();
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
    public final void p(vp9 vp9Var) {
        super.p(vp9Var);
        View view = vp9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
