package defpackage;
public final class lk6 {
    public static h46 a(long j, Object obj) {
        int i;
        h46 h46Var = (h46) euc.h(j, obj);
        if (!((t3) h46Var).a) {
            int size = h46Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            id9 h = ((id9) h46Var).h(i);
            euc.o(j, obj, h);
            return h;
        }
        return h46Var;
    }
}
