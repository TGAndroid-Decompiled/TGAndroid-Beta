package defpackage;
public final class ps6 implements hx4 {
    public final cf3 a;
    public final Object b;

    public ps6(cf3 cf3Var, Object obj) {
        this.a = cf3Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((hx4) this.a.b).apply(obj);
    }
}
