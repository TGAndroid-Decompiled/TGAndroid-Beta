package defpackage;
public final class d88 implements kg6, wd1 {
    public final fg6 a;
    public final zy4 b;
    public e88 c;
    public final f88 d;

    public d88(f88 f88Var, fg6 fg6Var, zy4 zy4Var) {
        zy4Var.getClass();
        this.d = f88Var;
        this.a = fg6Var;
        this.b = zy4Var;
        fg6Var.a(this);
    }

    @Override
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        if (dg6Var == dg6.ON_START) {
            f88 f88Var = this.d;
            lu luVar = f88Var.b;
            zy4 zy4Var = this.b;
            luVar.addLast(zy4Var);
            e88 e88Var = new e88(f88Var, zy4Var);
            zy4Var.b.add(e88Var);
            f88Var.c();
            zy4Var.c = new h53(0, f88Var, f88.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = e88Var;
        } else if (dg6Var == dg6.ON_STOP) {
            e88 e88Var2 = this.c;
            if (e88Var2 != null) {
                e88Var2.cancel();
            }
        } else if (dg6Var == dg6.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        e88 e88Var = this.c;
        if (e88Var != null) {
            e88Var.cancel();
        }
        this.c = null;
    }
}
