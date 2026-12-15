package defpackage;
public final class ih6 extends zp7 {
    public final ejd l;
    public v96 m;
    public w41 n;

    public ih6(ejd ejdVar) {
        this.l = ejdVar;
        if (ejdVar.a == null) {
            ejdVar.a = this;
        } else {
            irb.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        ejd ejdVar = this.l;
        ejdVar.b = true;
        ejdVar.d = false;
        ejdVar.c = false;
        ejdVar.i.drainPermits();
        ejdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(fz7 fz7Var) {
        super.h(fz7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        v96 v96Var = this.m;
        w41 w41Var = this.n;
        if (v96Var != null && w41Var != null) {
            super.h(w41Var);
            d(v96Var, w41Var);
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
