package defpackage;
public final class ad6 {
    public static bx5 a(long j, Object obj) {
        int i;
        bx5 bx5Var = (bx5) tic.h(j, obj);
        if (!((t3) bx5Var).a) {
            int size = bx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            a59 j2 = ((a59) bx5Var).j(i);
            tic.o(j, obj, j2);
            return j2;
        }
        return bx5Var;
    }
}
