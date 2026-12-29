package defpackage;
public final class v26 extends xx4 implements nx4 {
    public static final v26 a = new xx4(3, w26.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        w26 w26Var = (w26) obj;
        if (obj2 == null) {
            int i = w26.c;
            do {
                v = w26Var.v();
                if (!(v instanceof zv5)) {
                    throw null;
                }
            } while (w26Var.K(v) < 0);
            mth.c(w26Var, true, new ml6());
            throw null;
        }
        throw new ClassCastException();
    }
}
