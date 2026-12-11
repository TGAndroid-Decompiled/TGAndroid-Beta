package defpackage;
public final class e16 extends dw4 implements tv4 {
    public static final e16 a = new dw4(3, h16.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        h16 h16Var = (h16) obj;
        if (obj2 == null) {
            int i = h16.c;
            do {
                v = h16Var.v();
                if (!(v instanceof tu5)) {
                    throw null;
                }
            } while (h16Var.K(v) < 0);
            nze.c(h16Var, true, new b16(h16Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
