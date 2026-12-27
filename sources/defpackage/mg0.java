package defpackage;

import android.view.ViewGroup;
public final class mg0 extends k0g {
    public final ViewGroup a;
    public final pg0 b;

    public mg0(pg0 pg0Var, ViewGroup viewGroup) {
        this.b = pg0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
