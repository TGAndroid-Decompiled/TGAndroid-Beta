package defpackage;
public final class k86 extends w15 implements m15 {
    public static final k86 a = new w15(3, n86.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        n86 n86Var = (n86) obj;
        if (obj2 == null) {
            int i = n86.c;
            do {
                v = n86Var.v();
                if (!(v instanceof n16)) {
                    throw null;
                }
            } while (n86Var.K(v) < 0);
            xyg.c(n86Var, true, new h86(n86Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
