package defpackage;
public final class pr6 implements rb7 {
    public rb7[] a;

    @Override
    public final wd9 a(Class cls) {
        rb7[] rb7VarArr;
        for (rb7 rb7Var : this.a) {
            if (rb7Var.b(cls)) {
                return rb7Var.a(cls);
            }
        }
        xhc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (rb7 rb7Var : this.a) {
            if (rb7Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
