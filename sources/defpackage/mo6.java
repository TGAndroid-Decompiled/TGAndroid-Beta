package defpackage;
public final class mo6 implements vu4 {
    public final bo4 a;
    public final Object b;

    public mo6(bo4 bo4Var, Object obj) {
        this.a = bo4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((vu4) this.a.b).apply(obj);
    }
}
