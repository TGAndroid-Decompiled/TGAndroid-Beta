package defpackage;
public final class se6 extends sn7 {
    public final ffd l;
    public f76 m;
    public l41 n;

    public se6(ffd ffdVar) {
        this.l = ffdVar;
        if (ffdVar.a == null) {
            ffdVar.a = this;
        } else {
            knb.g("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        ffd ffdVar = this.l;
        ffdVar.b = true;
        ffdVar.d = false;
        ffdVar.c = false;
        ffdVar.i.drainPermits();
        ffdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(aw7 aw7Var) {
        super.h(aw7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        f76 f76Var = this.m;
        l41 l41Var = this.n;
        if (f76Var != null && l41Var != null) {
            super.h(l41Var);
            d(f76Var, l41Var);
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
