package defpackage;
public final class tr6 implements pb7 {
    public pb7[] a;

    @Override
    public final dd9 a(Class cls) {
        pb7[] pb7VarArr;
        for (pb7 pb7Var : this.a) {
            if (pb7Var.b(cls)) {
                return pb7Var.a(cls);
            }
        }
        xwf.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (pb7 pb7Var : this.a) {
            if (pb7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
