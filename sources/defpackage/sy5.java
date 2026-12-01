package defpackage;
public final class sy5 extends tu4 implements ju4 {
    public static final sy5 a = new tu4(3, vy5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        vy5 vy5Var = (vy5) obj;
        if (obj2 == null) {
            int i = vy5.c;
            do {
                v = vy5Var.v();
                if (!(v instanceof hs5)) {
                    throw null;
                }
            } while (vy5Var.K(v) < 0);
            ewe.c(vy5Var, true, new py5(vy5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
