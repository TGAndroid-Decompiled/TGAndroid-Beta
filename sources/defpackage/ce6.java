package defpackage;
public final class ce6 {
    public static oy5 a(long j, Object obj) {
        int i;
        oy5 oy5Var = (oy5) j5f.h(j, obj);
        if (!((t3) oy5Var).a) {
            int size = oy5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            h59 h = ((h59) oy5Var).h(i);
            j5f.o(j, obj, h);
            return h;
        }
        return oy5Var;
    }
}
