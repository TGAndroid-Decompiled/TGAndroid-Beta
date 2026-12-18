package defpackage;

import android.view.View;
public final class so0 implements wd, i68, y85 {
    public final jz0 a;

    public so0(jz0 jz0Var) {
        this.a = jz0Var;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        return this.a.U(codVar);
    }

    @Override
    public final int h() {
        return j6c.u0(j6c.b5, this.a.K0);
    }

    @Override
    public final void p(ee eeVar, int i) {
        this.a.dismiss();
        y65.b1(false, null);
    }
}
