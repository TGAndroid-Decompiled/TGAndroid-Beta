package defpackage;
public final class nm6 implements gt4 {
    public final dj4 a;
    public final Object b;

    public nm6(dj4 dj4Var, Object obj) {
        this.a = dj4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((gt4) this.a.b).apply(obj);
    }
}
