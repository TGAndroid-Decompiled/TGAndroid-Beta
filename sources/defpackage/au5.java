package defpackage;
public final class au5 extends v2 {
    public final cu5 d;

    public au5(cu5 cu5Var, int i) {
        super(cu5Var.size(), i);
        this.d = cu5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
