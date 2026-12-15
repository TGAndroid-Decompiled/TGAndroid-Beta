package defpackage;
public final class v1c {
    public static final u1c Companion = new Object();
    public final long a;
    public final long b;
    public final long c;

    public v1c(int i, long j, long j2, long j3) {
        if (1 == (i & 1)) {
            this.a = j;
            this.b = (i & 2) == 0 ? j * 1000 : j2;
            if ((i & 4) == 0) {
                this.c = j / 1000;
                return;
            } else {
                this.c = j3;
                return;
            }
        }
        f7f.a(i, 1, t1c.a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v1c) && this.a == ((v1c) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public v1c(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
