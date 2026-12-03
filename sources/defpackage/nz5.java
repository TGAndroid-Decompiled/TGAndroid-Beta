package defpackage;
public final class nz5 extends lv4 implements bv4 {
    public static final nz5 a = new lv4(3, oz5.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        Object v;
        oz5 oz5Var = (oz5) obj;
        if (obj2 == null) {
            int i = oz5.c;
            do {
                v = oz5Var.v();
                if (!(v instanceof at5)) {
                    throw null;
                }
            } while (oz5Var.K(v) < 0);
            cxe.c(oz5Var, true, new vh6());
            throw null;
        }
        throw new ClassCastException();
    }
}
