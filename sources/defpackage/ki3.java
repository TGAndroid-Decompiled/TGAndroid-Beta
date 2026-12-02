package defpackage;

import j$.util.Objects;
public final class ki3 extends ka {
    public final long c;

    public ki3(long j) {
        super(0, false);
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ki3) && this.c == ((ki3) obj).c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.c));
    }
}
