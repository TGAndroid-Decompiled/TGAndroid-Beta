package defpackage;

import java.util.List;
public final class r93 {
    public final b16 a;
    public final long b;
    public final long c;
    public final long d;

    public r93(long j, long j2, List list) {
        this.a = b16.q(list);
        this.b = j;
        this.c = j2;
        long j3 = -9223372036854775807L;
        if (j != -9223372036854775807L && j2 != -9223372036854775807L) {
            j3 = j + j2;
        }
        this.d = j3;
    }
}
