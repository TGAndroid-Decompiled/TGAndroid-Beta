package defpackage;

import android.view.ViewGroup;
public final class se0 extends jzd {
    public final ViewGroup a;
    public final ve0 b;

    public se0(ve0 ve0Var, ViewGroup viewGroup) {
        this.b = ve0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
