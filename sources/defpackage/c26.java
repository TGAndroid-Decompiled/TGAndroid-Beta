package defpackage;
public final class c26 extends qw4 implements gw4 {
    public static final c26 a = new qw4(3, d26.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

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
            i1f.c(d26Var, true, new mk6());
            throw null;
        }
        throw new ClassCastException();
    }
}
