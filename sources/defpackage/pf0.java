package defpackage;

import android.view.ViewGroup;
public final class pf0 extends nee {
    public final ViewGroup a;
    public final sf0 b;

    public pf0(sf0 sf0Var, ViewGroup viewGroup) {
        this.b = sf0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
