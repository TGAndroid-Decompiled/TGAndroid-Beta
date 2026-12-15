package defpackage;
public final class jr6 implements fw4 {
    public final xl4 a;
    public final Object b;

    public jr6(xl4 xl4Var, Object obj) {
        this.a = xl4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((fw4) this.a.b).apply(obj);
    }
}
