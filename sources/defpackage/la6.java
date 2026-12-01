package defpackage;
public final class la6 {
    public static ou5 a(long j, Object obj) {
        int i;
        ou5 ou5Var = (ou5) ifc.h(j, obj);
        if (!((t3) ou5Var).a) {
            int size = ou5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            i19 j2 = ((i19) ou5Var).j(i);
            ifc.o(j, obj, j2);
            return j2;
        }
        return ou5Var;
    }
}
