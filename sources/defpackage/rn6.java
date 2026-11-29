package defpackage;

import j$.util.Objects;
public final class rn6 implements Comparable {
    public final long a;
    public final long b;
    public final long c;

    public rn6(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override
    public final int compareTo(Object obj) {
        return Long.compare(this.a, ((rn6) obj).a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rn6)) {
            return false;
        }
        rn6 rn6Var = (rn6) obj;
        if (this.a == rn6Var.a && this.b == rn6Var.b && this.c == rn6Var.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c));
    }
}
