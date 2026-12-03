package defpackage;
public final class eb6 {
    public static iv5 a(long j, Object obj) {
        int i;
        iv5 iv5Var = (iv5) cgc.h(j, obj);
        if (!((t3) iv5Var).a) {
            int size = iv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            y19 j2 = ((y19) iv5Var).j(i);
            cgc.o(j, obj, j2);
            return j2;
        }
        return iv5Var;
    }
}
