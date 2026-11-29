package defpackage;

import android.view.ViewGroup;
public final class ve0 extends vvd {
    public final ViewGroup a;
    public final ye0 b;

    public ve0(ye0 ye0Var, ViewGroup viewGroup) {
        this.b = ye0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
