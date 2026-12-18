package defpackage;
public final class rm6 extends ew7 {
    public final fud l;
    public ef6 m;
    public n51 n;

    public rm6(fud fudVar) {
        this.l = fudVar;
        if (fudVar.a == null) {
            fudVar.a = this;
        } else {
            wzb.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        fud fudVar = this.l;
        fudVar.b = true;
        fudVar.d = false;
        fudVar.c = false;
        fudVar.i.drainPermits();
        fudVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(m58 m58Var) {
        super.h(m58Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        ef6 ef6Var = this.m;
        n51 n51Var = this.n;
        if (ef6Var != null && n51Var != null) {
            super.h(n51Var);
            d(ef6Var, n51Var);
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
