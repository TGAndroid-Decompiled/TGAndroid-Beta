package defpackage;
public final class qb6 {
    public static sv5 a(long j, Object obj) {
        int i;
        sv5 sv5Var = (sv5) shc.h(j, obj);
        if (!((t3) sv5Var).a) {
            int size = sv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            g39 j2 = ((g39) sv5Var).j(i);
            shc.o(j, obj, j2);
            return j2;
        }
        return sv5Var;
    }
}
