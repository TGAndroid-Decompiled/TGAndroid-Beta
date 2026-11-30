package defpackage;
public final class ad6 extends cm7 {
    public final cdd l;
    public n56 m;
    public o31 n;

    public ad6(cdd cddVar) {
        this.l = cddVar;
        if (cddVar.a == null) {
            cddVar.a = this;
        } else {
            llb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        cdd cddVar = this.l;
        cddVar.b = true;
        cddVar.d = false;
        cddVar.c = false;
        cddVar.i.drainPermits();
        cddVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(fu7 fu7Var) {
        super.h(fu7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        n56 n56Var = this.m;
        o31 o31Var = this.n;
        if (n56Var != null && o31Var != null) {
            super.h(o31Var);
            d(n56Var, o31Var);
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
