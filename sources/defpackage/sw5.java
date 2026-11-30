package defpackage;
public final class sw5 extends rt4 implements ht4 {
    public static final sw5 a = new rt4(3, tw5.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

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
            dte.c(tw5Var, true, new ze6());
            throw null;
        }
        throw new ClassCastException();
    }
}
