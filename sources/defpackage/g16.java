package defpackage;
public final class g16 extends fw4 implements vv4 {
    public static final g16 a = new fw4(3, j16.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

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
            wze.c(j16Var, true, new d16(j16Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
