package defpackage;
public final class qw5 extends rt4 implements ht4 {
    public static final qw5 a = new rt4(3, tw5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        tw5 tw5Var = (tw5) obj;
        if (obj2 == null) {
            int i = tw5.c;
            do {
                v = tw5Var.v();
                if (!(v instanceof gq5)) {
                    throw null;
                }
            } while (tw5Var.K(v) < 0);
            dte.c(tw5Var, true, new nw5(tw5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
