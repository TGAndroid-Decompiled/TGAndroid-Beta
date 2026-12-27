package defpackage;
public final class sm6 extends tm6 implements cg6 {
    public final fg6 e;
    public final lx7 f;

    public sm6(lx7 lx7Var, fg6 fg6Var, w68 w68Var) {
        super(lx7Var, w68Var);
        this.f = lx7Var;
        this.e = fg6Var;
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        fg6 fg6Var2 = this.e;
        wf6 wf6Var = fg6Var2.m().b;
        if (wf6Var == wf6.a) {
            this.f.h(this.a);
            return;
        }
        wf6 wf6Var2 = null;
        while (wf6Var2 != wf6Var) {
            a(e());
            wf6Var2 = wf6Var;
            wf6Var = fg6Var2.m().b;
        }
    }

    @Override
    public final void c() {
        this.e.m().b(this);
    }

    @Override
    public final boolean d(fg6 fg6Var) {
        if (this.e == fg6Var) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        if (this.e.m().b.compareTo(wf6.d) >= 0) {
            return true;
        }
        return false;
    }
}
