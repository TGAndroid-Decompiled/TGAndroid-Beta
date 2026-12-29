package defpackage;
public final class rh6 extends mr7 {
    public final bag l;
    public ha6 m;
    public f51 n;

    public rh6(bag bagVar) {
        this.l = bagVar;
        if (bagVar.a == null) {
            bagVar.a = this;
        } else {
            rfe.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        bag bagVar = this.l;
        bagVar.b = true;
        bagVar.d = false;
        bagVar.c = false;
        bagVar.i.drainPermits();
        bagVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(v08 v08Var) {
        super.h(v08Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        ha6 ha6Var = this.m;
        f51 f51Var = this.n;
        if (ha6Var != null && f51Var != null) {
            super.h(f51Var);
            d(ha6Var, f51Var);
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
