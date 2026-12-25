package defpackage;
public abstract class kt5 implements Comparable {
    public final String a;
    public final jt5 b;
    public final long c;
    public final int d;
    public final long e;
    public final by3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public kt5(String str, jt5 jt5Var, long j, int i, long j2, by3 by3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = jt5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = by3Var;
        this.h = str2;
        this.n = str3;
        this.r = j3;
        this.s = j4;
        this.w = z;
    }

    @Override
    public final int compareTo(Object obj) {
        Long l = (Long) obj;
        long longValue = l.longValue();
        long j = this.e;
        if (j > longValue) {
            return 1;
        }
        if (j < l.longValue()) {
            return -1;
        }
        return 0;
    }
}
