package defpackage;
public final class a26 extends qw4 implements gw4 {
    public static final a26 a = new qw4(3, d26.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        d26 d26Var = (d26) obj;
        if (obj2 == null) {
            int i = d26.c;
            do {
                v = d26Var.v();
                if (!(v instanceof ov5)) {
                    throw null;
                }
            } while (d26Var.K(v) < 0);
            i1f.c(d26Var, true, new x16(d26Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
