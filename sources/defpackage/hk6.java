package defpackage;
public final class hk6 {
    public static c46 a(long j, Object obj) {
        int i;
        c46 c46Var = (c46) ree.h(j, obj);
        if (!((t3) c46Var).a) {
            int size = c46Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            ee9 h = ((ee9) c46Var).h(i);
            ree.o(j, obj, h);
            return h;
        }
        return c46Var;
    }
}
