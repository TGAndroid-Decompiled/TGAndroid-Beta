package defpackage;
public final class c06 extends aw4 implements qv4 {
    public static final c06 a = new aw4(3, f06.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        f06 f06Var = (f06) obj;
        if (obj2 == null) {
            int i = f06.c;
            do {
                v = f06Var.v();
                if (!(v instanceof qt5)) {
                    throw null;
                }
            } while (f06Var.K(v) < 0);
            xye.c(f06Var, true, new zz5(f06Var));
            throw null;
        }
        throw new ClassCastException();
    }
}
