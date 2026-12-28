package defpackage;

import android.view.ViewGroup;
public final class tf0 extends crg {
    public final ViewGroup a;
    public final wf0 b;

    public tf0(wf0 wf0Var, ViewGroup viewGroup) {
        this.b = wf0Var;
        this.a = viewGroup;
    }

    @Override
    public final void a() {
        this.a.invalidate();
    }
}
