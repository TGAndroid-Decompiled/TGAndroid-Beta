package defpackage;
public final class q26 extends ax4 implements qw4 {
    public static final q26 a = new ax4(3, t26.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        t26 t26Var = (t26) obj;
        if (obj2 == null) {
            int i = t26.c;
            do {
                v = t26Var.v();
                if (!(v instanceof dw5)) {
                    throw null;
                }
            } while (t26Var.K(v) < 0);
            y4f.c(t26Var, true, new n26(t26Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
