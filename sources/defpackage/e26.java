package defpackage;
public final class e26 extends sw4 implements iw4 {
    public static final e26 a = new sw4(3, f26.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        f26 f26Var = (f26) obj;
        if (obj2 == null) {
            int i = f26.c;
            do {
                v = f26Var.v();
                if (!(v instanceof qv5)) {
                    throw null;
                }
            } while (f26Var.K(v) < 0);
            s1f.c(f26Var, true, new ok6());
            throw null;
        }
        throw new ClassCastException();
    }
}
