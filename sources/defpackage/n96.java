package defpackage;
public final class n96 {
    public static rt5 a(long j, Object obj) {
        int i;
        rt5 rt5Var = (rt5) bec.h(j, obj);
        if (!((t3) rt5Var).a) {
            int size = rt5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            e09 j2 = ((e09) rt5Var).j(i);
            bec.o(j, obj, j2);
            return j2;
        }
        return rt5Var;
    }
}
