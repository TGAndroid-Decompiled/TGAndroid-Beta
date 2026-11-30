package defpackage;
public final class k86 {
    public static os5 a(long j, Object obj) {
        int i;
        os5 os5Var = (os5) ucc.h(j, obj);
        if (!((t3) os5Var).a) {
            int size = os5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            vy8 j2 = ((vy8) os5Var).j(i);
            ucc.o(j, obj, j2);
            return j2;
        }
        return os5Var;
    }
}
