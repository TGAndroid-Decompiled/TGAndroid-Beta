package defpackage;
public final class if6 extends jo7 {
    public final zgd l;
    public u76 m;
    public r41 n;

    public if6(zgd zgdVar) {
        this.l = zgdVar;
        if (zgdVar.a == null) {
            zgdVar.a = this;
        } else {
            fpb.c("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        zgd zgdVar = this.l;
        zgdVar.b = true;
        zgdVar.d = false;
        zgdVar.c = false;
        zgdVar.i.drainPermits();
        zgdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(qx7 qx7Var) {
        super.h(qx7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        u76 u76Var = this.m;
        r41 r41Var = this.n;
        if (u76Var != null && r41Var != null) {
            super.h(r41Var);
            d(u76Var, r41Var);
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
