package defpackage;
public final class k76 extends x05 implements n05 {
    public static final k76 a = new x05(3, n76.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        n76 n76Var = (n76) obj;
        if (obj2 == null) {
            int i = n76.c;
            do {
                v = n76Var.v();
                if (!(v instanceof o06)) {
                    throw null;
                }
            } while (n76Var.K(v) < 0);
            ddf.c(n76Var, true, new h76(n76Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
