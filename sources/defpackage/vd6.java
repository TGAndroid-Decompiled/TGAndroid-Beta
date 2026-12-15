package defpackage;
public final class vd6 {
    public static vx5 a(long j, Object obj) {
        int i;
        vx5 vx5Var = (vx5) ckc.h(j, obj);
        if (!((t3) vx5Var).a) {
            int size = vx5Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            r59 j2 = ((r59) vx5Var).j(i);
            ckc.o(j, obj, j2);
            return j2;
        }
        return vx5Var;
    }
}
