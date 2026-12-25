package defpackage;

import java.math.RoundingMode;
public abstract class jhf {
    public static int a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long g0 = swc.g0(j, 8000000L, j2, RoundingMode.HALF_UP);
            if (g0 > 0 && g0 <= 2147483647L) {
                return (int) g0;
            }
        }
        return -2147483647;
    }
}
