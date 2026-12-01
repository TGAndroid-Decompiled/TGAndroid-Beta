package defpackage;
public final class bw7 implements gb1 {
    public final bs4 a;
    public final cw7 b;

    public bw7(cw7 cw7Var, bs4 bs4Var) {
        this.b = cw7Var;
        this.a = bs4Var;
    }

    @Override
    public final void cancel() {
        cw7 cw7Var = this.b;
        js jsVar = cw7Var.b;
        bs4 bs4Var = this.a;
        jsVar.remove(bs4Var);
        if (vu5.a(cw7Var.c, bs4Var)) {
            bs4Var.a();
            cw7Var.c = null;
        }
        bs4Var.b.remove(this);
        rt4 rt4Var = bs4Var.c;
        if (rt4Var != null) {
            rt4Var.invoke();
        }
        bs4Var.c = null;
    }
}
