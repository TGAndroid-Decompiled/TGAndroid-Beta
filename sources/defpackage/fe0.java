package defpackage;

import android.view.ViewGroup;
public final class fe0 extends jyd {
    public final ViewGroup a;
    public final ie0 b;

    public fe0(ie0 ie0Var, ViewGroup viewGroup) {
        this.b = ie0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
