package defpackage;
public final class fb6 {
    public static jv5 a(long j, Object obj) {
        int i;
        jv5 jv5Var = (jv5) dgc.h(j, obj);
        if (!((t3) jv5Var).a) {
            int size = jv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            z19 j2 = ((z19) jv5Var).j(i);
            dgc.o(j, obj, j2);
            return j2;
        }
        return jv5Var;
    }
}
