package defpackage;
public final class gb6 {
    public static kv5 a(long j, Object obj) {
        int i;
        kv5 kv5Var = (kv5) dgc.h(j, obj);
        if (!((t3) kv5Var).a) {
            int size = kv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            z19 j2 = ((z19) kv5Var).j(i);
            dgc.o(j, obj, j2);
            return j2;
        }
        return kv5Var;
    }
}
