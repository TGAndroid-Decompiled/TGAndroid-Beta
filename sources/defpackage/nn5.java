package defpackage;
public abstract class nn5 implements Comparable {
    public final String a;
    public final mn5 b;
    public final long c;
    public final int d;
    public final long e;
    public final hu3 f;
    public final String h;
    public final String n;
    public final long r;
    public final long s;
    public final boolean w;

    public nn5(String str, mn5 mn5Var, long j, int i, long j2, hu3 hu3Var, String str2, String str3, long j3, long j4, boolean z) {
        this.a = str;
        this.b = mn5Var;
        this.c = j;
        this.d = i;
        this.e = j2;
        this.f = hu3Var;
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
