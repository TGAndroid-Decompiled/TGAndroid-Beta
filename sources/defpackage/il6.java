package defpackage;
public final class il6 implements k57 {
    public k57[] a;

    @Override
    public final d59 a(Class cls) {
        k57[] k57VarArr;
        for (k57 k57Var : this.a) {
            if (k57Var.b(cls)) {
                return k57Var.a(cls);
            }
        }
        n1d.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (k57 k57Var : this.a) {
            if (k57Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
