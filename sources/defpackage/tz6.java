package defpackage;

import j$.util.Objects;
public final class tz6 implements Comparable {
    public final long a;
    public final long b;
    public final long c;

    public tz6(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((tz6) obj).a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz6)) {
            return false;
        }
        tz6 tz6Var = (tz6) obj;
        if (this.a == tz6Var.a && this.b == tz6Var.b && this.c == tz6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c));
    }
}
