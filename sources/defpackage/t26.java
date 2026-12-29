package defpackage;
public final class t26 extends xx4 implements nx4 {
    public static final t26 a = new xx4(3, w26.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        w26 w26Var = (w26) obj;
        if (obj2 == null) {
            int i = w26.c;
            do {
                v = w26Var.v();
                if (!(v instanceof zv5)) {
                    throw null;
                }
            } while (w26Var.K(v) < 0);
            mth.c(w26Var, true, new q26(w26Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
