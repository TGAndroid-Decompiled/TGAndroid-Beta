package defpackage;
public final class ao6 implements n77 {
    public n77[] a;

    @Override
    public final v79 a(Class cls) {
        n77[] n77VarArr;
        for (n77 n77Var : this.a) {
            if (n77Var.b(cls)) {
                return n77Var.a(cls);
            }
        }
        w7g.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (n77 n77Var : this.a) {
            if (n77Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
