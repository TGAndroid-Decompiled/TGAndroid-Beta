package defpackage;
public final class ao6 extends px7 {
    public final swd l;
    public ng6 m;
    public n61 n;

    public ao6(swd swdVar) {
        this.l = swdVar;
        if (swdVar.a == null) {
            swdVar.a = this;
        } else {
            w5c.h("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        swd swdVar = this.l;
        swdVar.b = true;
        swdVar.d = false;
        swdVar.c = false;
        swdVar.i.drainPermits();
        swdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(b78 b78Var) {
        super.h(b78Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        ng6 ng6Var = this.m;
        n61 n61Var = this.n;
        if (ng6Var != null && n61Var != null) {
            super.h(n61Var);
            d(ng6Var, n61Var);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
