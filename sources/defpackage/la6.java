package defpackage;
public final class la6 {
    public static pu5 a(long j, Object obj) {
        int i;
        pu5 pu5Var = (pu5) gfc.h(j, obj);
        if (!((t3) pu5Var).a) {
            int size = pu5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            h19 j2 = ((h19) pu5Var).j(i);
            gfc.o(j, obj, j2);
            return j2;
        }
        return pu5Var;
    }
}
