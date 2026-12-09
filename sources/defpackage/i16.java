package defpackage;
public final class i16 extends fw4 implements vv4 {
    public static final i16 a = new fw4(3, j16.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        j16 j16Var = (j16) obj;
        if (obj2 == null) {
            int i = j16.c;
            do {
                v = j16Var.v();
                if (!(v instanceof uu5)) {
                    throw null;
                }
            } while (j16Var.K(v) < 0);
            wze.c(j16Var, true, new rj6());
            throw null;
        }
        throw new ClassCastException();
    }
}
