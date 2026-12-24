package defpackage;
public final class nk6 {
    public static k46 a(long j, Object obj) {
        int i;
        k46 k46Var = (k46) nvc.h(j, obj);
        if (!((t3) k46Var).a) {
            int size = k46Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            he9 h = ((he9) k46Var).h(i);
            nvc.o(j, obj, h);
            return h;
        }
        return k46Var;
    }
}
