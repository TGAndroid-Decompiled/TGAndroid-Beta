package defpackage;
public final class nh6 extends fq7 {
    public final rjd l;
    public aa6 m;
    public w41 n;

    public nh6(rjd rjdVar) {
        this.l = rjdVar;
        if (rjdVar.a == null) {
            rjdVar.a = this;
        } else {
            vrb.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        rjd rjdVar = this.l;
        rjdVar.b = true;
        rjdVar.d = false;
        rjdVar.c = false;
        rjdVar.i.drainPermits();
        rjdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(lz7 lz7Var) {
        super.h(lz7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        aa6 aa6Var = this.m;
        w41 w41Var = this.n;
        if (aa6Var != null && w41Var != null) {
            super.h(w41Var);
            d(aa6Var, w41Var);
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
