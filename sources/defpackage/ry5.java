package defpackage;
public final class ry5 extends su4 implements iu4 {
    public static final ry5 a = new su4(3, uy5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        uy5 uy5Var = (uy5) obj;
        if (obj2 == null) {
            int i = uy5.c;
            do {
                v = uy5Var.v();
                if (!(v instanceof gs5)) {
                    throw null;
                }
            } while (uy5Var.K(v) < 0);
            fwe.c(uy5Var, true, new oy5(uy5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
