package defpackage;
public final class lh6 extends dq7 {
    public final pjd l;
    public y96 m;
    public w41 n;

    public lh6(pjd pjdVar) {
        this.l = pjdVar;
        if (pjdVar.a == null) {
            pjdVar.a = this;
        } else {
            trb.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        pjd pjdVar = this.l;
        pjdVar.b = true;
        pjdVar.d = false;
        pjdVar.c = false;
        pjdVar.i.drainPermits();
        pjdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(jz7 jz7Var) {
        super.h(jz7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        y96 y96Var = this.m;
        w41 w41Var = this.n;
        if (y96Var != null && w41Var != null) {
            super.h(w41Var);
            d(y96Var, w41Var);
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
