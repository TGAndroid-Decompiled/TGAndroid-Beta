package defpackage;
public final class f96 {
    public static jt5 a(long j, Object obj) {
        int i;
        jt5 jt5Var = (jt5) fdc.h(j, obj);
        if (!((t3) jt5Var).a) {
            int size = jt5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            ez8 j2 = ((ez8) jt5Var).j(i);
            fdc.o(j, obj, j2);
            return j2;
        }
        return jt5Var;
    }
}
