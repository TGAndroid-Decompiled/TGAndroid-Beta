package defpackage;
public final class d26 extends tw4 implements jw4 {
    public static final d26 a = new tw4(3, g26.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        g26 g26Var = (g26) obj;
        if (obj2 == null) {
            int i = g26.c;
            do {
                v = g26Var.v();
                if (!(v instanceof rv5)) {
                    throw null;
                }
            } while (g26Var.K(v) < 0);
            u1f.c(g26Var, true, new a26(g26Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
