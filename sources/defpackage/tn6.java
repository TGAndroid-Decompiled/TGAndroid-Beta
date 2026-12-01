package defpackage;
public final class tn6 implements cu4 {
    public final th4 a;
    public final Object b;

    public tn6(th4 th4Var, Object obj) {
        this.a = th4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((cu4) this.a.b).apply(obj);
    }
}
