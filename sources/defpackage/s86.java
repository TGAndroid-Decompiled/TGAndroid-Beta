package defpackage;
public final class s86 extends c25 implements s15 {
    public static final s86 a = new c25(3, v86.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        v86 v86Var = (v86) obj;
        if (obj2 == null) {
            int i = v86.c;
            do {
                v = v86Var.v();
                if (!(v instanceof v16)) {
                    throw null;
                }
            } while (v86Var.K(v) < 0);
            qff.c(v86Var, true, new p86(v86Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
