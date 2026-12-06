package defpackage;
public final class vb6 {
    public static xv5 a(long j, Object obj) {
        int i;
        xv5 xv5Var = (xv5) zhc.h(j, obj);
        if (!((t3) xv5Var).a) {
            int size = xv5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            p39 j2 = ((p39) xv5Var).j(i);
            zhc.o(j, obj, j2);
            return j2;
        }
        return xv5Var;
    }
}
