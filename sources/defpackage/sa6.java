package defpackage;
public final class sa6 {
    public static fv5 a(long j, Object obj) {
        int i;
        fv5 fv5Var = (fv5) ehf.h(j, obj);
        if (!((u3) fv5Var).a) {
            int size = fv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            r19 h = ((r19) fv5Var).h(i);
            ehf.o(j, obj, h);
            return h;
        }
        return fv5Var;
    }
}
