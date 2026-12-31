package defpackage;

import android.view.ViewGroup;
public final class nf0 extends p2h {
    public final ViewGroup a;
    public final qf0 b;

    public nf0(qf0 qf0Var, ViewGroup viewGroup) {
        this.b = qf0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
