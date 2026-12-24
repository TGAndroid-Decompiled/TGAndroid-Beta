package defpackage;
public final class jv5 extends v2 {
    public final lv5 d;

    public jv5(lv5 lv5Var, int i) {
        super(lv5Var.size(), i);
        this.d = lv5Var;
    }

    @Override
    public final Object a(int i) {
        return this.d.get(i);
    }
}
