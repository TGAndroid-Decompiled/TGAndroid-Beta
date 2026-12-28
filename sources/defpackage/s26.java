package defpackage;
public final class s26 extends wx4 implements mx4 {
    public static final s26 a = new wx4(3, v26.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        v26 v26Var = (v26) obj;
        if (obj2 == null) {
            int i = v26.c;
            do {
                v = v26Var.v();
                if (!(v instanceof xv5)) {
                    throw null;
                }
            } while (v26Var.K(v) < 0);
            tph.c(v26Var, true, new p26(v26Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
