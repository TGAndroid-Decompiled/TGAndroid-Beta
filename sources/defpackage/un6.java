package defpackage;
public final class un6 implements du4 {
    public final uh4 a;
    public final Object b;

    public un6(uh4 uh4Var, Object obj) {
        this.a = uh4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((du4) this.a.b).apply(obj);
    }
}
