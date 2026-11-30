package defpackage;
public final class sl6 implements bt4 {
    public final hk4 a;
    public final Object b;

    public sl6(hk4 hk4Var, Object obj) {
        this.a = hk4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((bt4) this.a.b).apply(obj);
    }
}
