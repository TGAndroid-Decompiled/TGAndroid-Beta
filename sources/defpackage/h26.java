package defpackage;
public final class h26 extends vw4 implements lw4 {
    public static final h26 a = new vw4(3, i26.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        i26 i26Var = (i26) obj;
        if (obj2 == null) {
            int i = i26.c;
            do {
                v = i26Var.v();
                if (!(v instanceof tv5)) {
                    throw null;
                }
            } while (i26Var.K(v) < 0);
            w1f.c(i26Var, true, new rk6());
            throw null;
        }
        throw new ClassCastException();
    }
}
