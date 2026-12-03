package defpackage;
public final class re6 extends rn7 {
    public final efd l;
    public e76 m;
    public l41 n;

    public re6(efd efdVar) {
        this.l = efdVar;
        if (efdVar.a == null) {
            efdVar.a = this;
        } else {
            jnb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        efd efdVar = this.l;
        efdVar.b = true;
        efdVar.d = false;
        efdVar.c = false;
        efdVar.i.drainPermits();
        efdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(zv7 zv7Var) {
        super.h(zv7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        e76 e76Var = this.m;
        l41 l41Var = this.n;
        if (e76Var != null && l41Var != null) {
            super.h(l41Var);
            d(e76Var, l41Var);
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
