package defpackage;
public final class c08 implements v96, gc1 {
    public final q96 a;
    public final au4 b;
    public d08 c;
    public final e08 d;

    public c08(e08 e08Var, q96 q96Var, au4 au4Var) {
        au4Var.getClass();
        this.d = e08Var;
        this.a = q96Var;
        this.b = au4Var;
        q96Var.a(this);
    }

    @Override
    public final void b(y96 y96Var, o96 o96Var) {
        if (o96Var == o96.ON_START) {
            e08 e08Var = this.d;
            kt ktVar = e08Var.b;
            au4 au4Var = this.b;
            ktVar.addLast(au4Var);
            d08 d08Var = new d08(e08Var, au4Var);
            au4Var.b.add(d08Var);
            e08Var.c();
            au4Var.c = new z23(0, e08Var, e08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = d08Var;
        } else if (o96Var == o96.ON_STOP) {
            d08 d08Var2 = this.c;
            if (d08Var2 != null) {
                d08Var2.cancel();
            }
        } else if (o96Var == o96.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        d08 d08Var = this.c;
        if (d08Var != null) {
            d08Var.cancel();
        }
        this.c = null;
    }
}
