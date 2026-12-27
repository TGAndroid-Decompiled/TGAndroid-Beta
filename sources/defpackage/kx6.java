package defpackage;
public final class kx6 implements hh7 {
    public hh7[] a;

    @Override
    public final lk9 a(Class cls) {
        hh7[] hh7VarArr;
        for (hh7 hh7Var : this.a) {
            if (hh7Var.b(cls)) {
                return hh7Var.a(cls);
            }
        }
        y5f.c("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (hh7 hh7Var : this.a) {
            if (hh7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
