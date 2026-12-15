package defpackage;
public final class f26 extends vw4 implements lw4 {
    public static final f26 a = new vw4(3, i26.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        i26 i26Var = (i26) obj;
        if (obj2 == null) {
            int i = i26.c;
            do {
                v = i26Var.v();
                if (!(v instanceof tv5)) {
                    throw null;
                }
            } while (i26Var.K(v) < 0);
            w1f.c(i26Var, true, new c26(i26Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
