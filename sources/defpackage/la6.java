package defpackage;
public final class la6 {
    public static ou5 a(long j, Object obj) {
        int i;
        ou5 ou5Var = (ou5) dfc.h(j, obj);
        if (!((t3) ou5Var).a) {
            int size = ou5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            e19 j2 = ((e19) ou5Var).j(i);
            dfc.o(j, obj, j2);
            return j2;
        }
        return ou5Var;
    }
}
