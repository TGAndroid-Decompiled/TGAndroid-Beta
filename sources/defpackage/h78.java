package defpackage;
public final class h78 implements ud1 {
    public final xy4 a;
    public final i78 b;

    public h78(i78 i78Var, xy4 xy4Var) {
        this.b = i78Var;
        this.a = xy4Var;
    }

    @Override
    public final void cancel() {
        i78 i78Var = this.b;
        lu luVar = i78Var.b;
        xy4 xy4Var = this.a;
        luVar.remove(xy4Var);
        if (n46.a(i78Var.c, xy4Var)) {
            xy4Var.a();
            i78Var.c = null;
        }
        xy4Var.b.remove(this);
        y05 y05Var = xy4Var.c;
        if (y05Var != null) {
            y05Var.invoke();
        }
        xy4Var.c = null;
    }
}
