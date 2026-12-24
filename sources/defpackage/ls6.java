package defpackage;
public final class ls6 implements kw4 {
    public final pr4 a;
    public final Object b;

    public ls6(pr4 pr4Var, Object obj) {
        this.a = pr4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((kw4) this.a.b).apply(obj);
    }
}
