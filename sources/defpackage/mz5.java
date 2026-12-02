package defpackage;
public final class mz5 extends mv4 implements cv4 {
    public static final mz5 a = new mv4(3, pz5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        pz5 pz5Var = (pz5) obj;
        if (obj2 == null) {
            int i = pz5.c;
            do {
                v = pz5Var.v();
                if (!(v instanceof bt5)) {
                    throw null;
                }
            } while (pz5Var.K(v) < 0);
            dxe.c(pz5Var, true, new jz5(pz5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
