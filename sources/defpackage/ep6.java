package defpackage;
public final class ep6 implements kv4 {
    public final kt4 a;
    public final Object b;

    public ep6(kt4 kt4Var, Object obj) {
        this.a = kt4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((kv4) this.a.b).apply(obj);
    }
}
