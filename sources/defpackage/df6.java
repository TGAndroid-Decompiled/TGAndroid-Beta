package defpackage;
public final class df6 extends do7 {
    public final tgd l;
    public p76 m;
    public m41 n;

    public df6(tgd tgdVar) {
        this.l = tgdVar;
        if (tgdVar.a == null) {
            tgdVar.a = this;
        } else {
            xob.c("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        tgd tgdVar = this.l;
        tgdVar.b = true;
        tgdVar.d = false;
        tgdVar.c = false;
        tgdVar.i.drainPermits();
        tgdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(jx7 jx7Var) {
        super.h(jx7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        p76 p76Var = this.m;
        m41 m41Var = this.n;
        if (p76Var != null && m41Var != null) {
            super.h(m41Var);
            d(p76Var, m41Var);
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
