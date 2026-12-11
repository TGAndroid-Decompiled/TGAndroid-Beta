package defpackage;
public final class mg6 extends dp7 {
    public final khd l;
    public z86 m;
    public w41 n;

    public mg6(khd khdVar) {
        this.l = khdVar;
        if (khdVar.a == null) {
            khdVar.a = this;
        } else {
            xpb.d("There is already a listener registered");
            throw null;
        }
    }

    @Override
    public final void e() {
        khd khdVar = this.l;
        khdVar.b = true;
        khdVar.d = false;
        khdVar.c = false;
        khdVar.i.drainPermits();
        khdVar.c();
    }

    @Override
    public final void f() {
        this.l.b = false;
    }

    @Override
    public final void h(iy7 iy7Var) {
        super.h(iy7Var);
        this.m = null;
        this.n = null;
    }

    public final void j() {
        z86 z86Var = this.m;
        w41 w41Var = this.n;
        if (z86Var != null && w41Var != null) {
            super.h(w41Var);
            d(z86Var, w41Var);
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
