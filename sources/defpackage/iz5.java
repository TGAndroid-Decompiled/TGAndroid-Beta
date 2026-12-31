package defpackage;
public final class iz5 extends hv4 implements xu4 {
    public static final iz5 a = new hv4(3, lz5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        lz5 lz5Var = (lz5) obj;
        if (obj2 == null) {
            int i = lz5.c;
            do {
                v = lz5Var.v();
                if (!(v instanceof ps5)) {
                    throw null;
                }
            } while (lz5Var.K(v) < 0);
            s1i.c(lz5Var, true, new fz5(lz5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
