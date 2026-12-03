package defpackage;
public final class nz5 extends nv4 implements dv4 {
    public static final nz5 a = new nv4(3, qz5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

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
            cxe.c(qz5Var, true, new kz5(qz5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
