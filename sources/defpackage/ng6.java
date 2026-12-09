package defpackage;
public final class ng6 extends qp7 {
    public final shd l;
    public b96 m;
    public w41 n;

    public ng6(shd shdVar) {
        this.l = shdVar;
        if (shdVar.a == null) {
            shdVar.a = this;
        } else {
            bqb.d("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        shd shdVar = this.l;
        shdVar.b = true;
        shdVar.d = false;
        shdVar.c = false;
        shdVar.i.drainPermits();
        shdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(vy7 vy7Var) {
        super.h(vy7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        b96 b96Var = this.m;
        w41 w41Var = this.n;
        if (b96Var != null && w41Var != null) {
            super.h(w41Var);
            d(b96Var, w41Var);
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
