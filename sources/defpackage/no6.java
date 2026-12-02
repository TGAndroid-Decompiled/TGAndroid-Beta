package defpackage;
public final class no6 implements wu4 {
    public final co4 a;
    public final Object b;

    public no6(co4 co4Var, Object obj) {
        this.a = co4Var;
        this.b = obj;
    }

    @Override
    public final Object apply(Object obj) {
        return ((wu4) this.a.b).apply(obj);
    }
}
