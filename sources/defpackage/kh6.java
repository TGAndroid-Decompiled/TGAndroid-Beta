package defpackage;
public final class kh6 extends cq7 {
    public final njd l;
    public x96 m;
    public w41 n;

    public kh6(njd njdVar) {
        this.l = njdVar;
        if (njdVar.a == null) {
            njdVar.a = this;
        } else {
            prb.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        njd njdVar = this.l;
        njdVar.b = true;
        njdVar.d = false;
        njdVar.c = false;
        njdVar.i.drainPermits();
        njdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(iz7 iz7Var) {
        super.h(iz7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        x96 x96Var = this.m;
        w41 w41Var = this.n;
        if (x96Var != null && w41Var != null) {
            super.h(w41Var);
            d(x96Var, w41Var);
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
