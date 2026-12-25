package defpackage;
public final class p86 extends a25 implements q15 {
    public static final p86 a = new a25(3, s86.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        s86 s86Var = (s86) obj;
        if (obj2 == null) {
            int i = s86.c;
            do {
                v = s86Var.v();
                if (!(v instanceof r16)) {
                    throw null;
                }
            } while (s86Var.K(v) < 0);
            ief.c(s86Var, true, new m86(s86Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
