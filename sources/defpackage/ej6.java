package defpackage;
public final class ej6 {
    public static d36 a(long j, Object obj) {
        int i;
        d36 d36Var = (d36) ftc.h(j, obj);
        if (!((t3) d36Var).a) {
            int size = d36Var.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            pc9 j2 = ((pc9) d36Var).j(i);
            ftc.o(j, obj, j2);
            return j2;
        }
        return d36Var;
    }
}
