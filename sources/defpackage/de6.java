package defpackage;
public final class de6 extends hn7 {
    public final qhg l;
    public w66 m;
    public t41 n;

    public de6(qhg qhgVar) {
        this.l = qhgVar;
        if (qhgVar.a == null) {
            qhgVar.a = this;
        } else {
            une.b("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        qhg qhgVar = this.l;
        qhgVar.b = true;
        qhgVar.d = false;
        qhgVar.c = false;
        qhgVar.i.drainPermits();
        qhgVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(ow7 ow7Var) {
        super.h(ow7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        w66 w66Var = this.m;
        t41 t41Var = this.n;
        if (w66Var != null && t41Var != null) {
            super.h(t41Var);
            d(w66Var, t41Var);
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
