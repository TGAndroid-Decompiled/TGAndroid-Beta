package defpackage;
public final class pda implements fp4 {
    public final au8 a;

    public pda(au8 au8Var) {
        this.a = au8Var;
    }

    @Override
    public final Object c(Object obj, wy2 wy2Var) {
        Object a = this.a.e.a(wy2Var, obj);
        if (a == sz2.a) {
            return a;
        }
        return ffc.a;
    }
}
