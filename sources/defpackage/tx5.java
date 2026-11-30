package defpackage;
public final class tx5 extends wt4 implements mt4 {
    public static final tx5 a = new wt4(3, wx5.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        wx5 wx5Var = (wx5) obj;
        if (obj2 == null) {
            int i = wx5.c;
            do {
                v = wx5Var.v();
                if (!(v instanceof kr5)) {
                    throw null;
                }
            } while (wx5Var.K(v) < 0);
            yue.c(wx5Var, true, new qx5(wx5Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
