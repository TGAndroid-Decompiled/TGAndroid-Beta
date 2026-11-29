package defpackage;
public final class rc6 extends vl7 {
    public final wbd l;
    public f56 m;
    public n41 n;

    public rc6(wbd wbdVar) {
        this.l = wbdVar;
        if (wbdVar.a == null) {
            wbdVar.a = this;
        } else {
            okb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        wbd wbdVar = this.l;
        wbdVar.b = true;
        wbdVar.d = false;
        wbdVar.c = false;
        wbdVar.i.drainPermits();
        wbdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(ht7 ht7Var) {
        super.h(ht7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        f56 f56Var = this.m;
        n41 n41Var = this.n;
        if (f56Var != null && n41Var != null) {
            super.h(n41Var);
            d(f56Var, n41Var);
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
