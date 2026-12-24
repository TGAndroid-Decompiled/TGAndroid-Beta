package defpackage;
public final class e88 implements wd1 {
    public final zy4 a;
    public final f88 b;

    public e88(f88 f88Var, zy4 zy4Var) {
        this.b = f88Var;
        this.a = zy4Var;
    }

    @Override
    public final void cancel() {
        f88 f88Var = this.b;
        lu luVar = f88Var.b;
        zy4 zy4Var = this.a;
        luVar.remove(zy4Var);
        if (q46.a(f88Var.c, zy4Var)) {
            zy4Var.a();
            f88Var.c = null;
        }
        zy4Var.b.remove(this);
        a15 a15Var = zy4Var.c;
        if (a15Var != null) {
            a15Var.invoke();
        }
        zy4Var.c = null;
    }
}
