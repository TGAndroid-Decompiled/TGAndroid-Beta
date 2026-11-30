package defpackage;

import android.view.View;
public final class h71 implements z89 {
    public final l99 a;
    public final i71 b;

    public h71(i71 i71Var, l99 l99Var) {
        this.b = i71Var;
        this.a = l99Var;
    }

    @Override
    public final void e(int i, View view) {
        x71 x71Var = this.b.f;
        l99 l99Var = this.a;
        j71 j71Var = (j71) l99Var.getAdapter();
        q71 q71Var = (q71) j71Var.e.get(i);
        if (view instanceof vla) {
            int i2 = x71.H;
            x71Var.c(q71Var, (s71) j71Var, l99Var);
            return;
        }
        m71 m71Var = x71Var.G;
        if (m71Var != null) {
            m71Var.g(q71Var.c, q71Var.d, false);
        }
    }
}
