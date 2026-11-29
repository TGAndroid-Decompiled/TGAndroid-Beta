package defpackage;
public final class lx5 extends wt4 implements mt4 {
    public static final lx5 a = new wt4(3, ox5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        ox5 ox5Var = (ox5) obj;
        if (obj2 == null) {
            int i = ox5.c;
            do {
                v = ox5Var.v();
                if (!(v instanceof cr5)) {
                    throw null;
                }
            } while (ox5Var.K(v) < 0);
            qte.c(ox5Var, true, new ix5(ox5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
