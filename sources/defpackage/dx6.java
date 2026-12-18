package defpackage;
public final class dx6 implements h05 {
    public final br4 a;
    public final Object b;

    public dx6(br4 br4Var, Object obj) {
        this.a = br4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((h05) this.a.b).apply(obj);
    }
}
