package defpackage;
public final class tn6 extends lx7 {
    public final zff l;
    public fg6 m;
    public h61 n;

    public tn6(zff zffVar) {
        this.l = zffVar;
        if (zffVar.a == null) {
            zffVar.a = this;
        } else {
            dld.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        zff zffVar = this.l;
        zffVar.b = true;
        zffVar.d = false;
        zffVar.c = false;
        zffVar.i.drainPermits();
        zffVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(w68 w68Var) {
        super.h(w68Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        fg6 fg6Var = this.m;
        h61 h61Var = this.n;
        if (fg6Var != null && h61Var != null) {
            super.h(h61Var);
            d(fg6Var, h61Var);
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
