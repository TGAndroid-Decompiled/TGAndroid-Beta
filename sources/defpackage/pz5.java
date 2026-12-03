package defpackage;
public final class pz5 extends nv4 implements dv4 {
    public static final pz5 a = new nv4(3, qz5.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        qz5 qz5Var = (qz5) obj;
        if (obj2 == null) {
            int i = qz5.c;
            do {
                v = qz5Var.v();
                if (!(v instanceof ct5)) {
                    throw null;
                }
            } while (qz5Var.K(v) < 0);
            cxe.c(qz5Var, true, new xh6());
            throw null;
        }
        throw new ClassCastException();
    }
}
