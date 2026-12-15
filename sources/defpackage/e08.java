package defpackage;
public final class e08 implements x96, gc1 {
    public final s96 a;
    public final au4 b;
    public f08 c;
    public final g08 d;

    public e08(g08 g08Var, s96 s96Var, au4 au4Var) {
        au4Var.getClass();
        this.d = g08Var;
        this.a = s96Var;
        this.b = au4Var;
        s96Var.a(this);
    }

    @Override
    public final void b(aa6 aa6Var, q96 q96Var) {
        if (q96Var == q96.ON_START) {
            g08 g08Var = this.d;
            kt ktVar = g08Var.b;
            au4 au4Var = this.b;
            ktVar.addLast(au4Var);
            f08 f08Var = new f08(g08Var, au4Var);
            au4Var.b.add(f08Var);
            g08Var.c();
            au4Var.c = new z23(0, g08Var, g08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = f08Var;
        } else if (q96Var == q96.ON_STOP) {
            f08 f08Var2 = this.c;
            if (f08Var2 != null) {
                f08Var2.cancel();
            }
        } else if (q96Var == q96.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        f08 f08Var = this.c;
        if (f08Var != null) {
            f08Var.cancel();
        }
        this.c = null;
    }
}
