package defpackage;
public final class ae6 {
    public static ay5 a(long j, Object obj) {
        int i;
        ay5 ay5Var = (ay5) nkc.h(j, obj);
        if (!((t3) ay5Var).a) {
            int size = ay5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            x59 j2 = ((x59) ay5Var).j(i);
            nkc.o(j, obj, j2);
            return j2;
        }
        return ay5Var;
    }
}
