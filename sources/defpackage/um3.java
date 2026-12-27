package defpackage;

import j$.util.Objects;
public final class um3 extends na {
    public final long c;

    public um3(long j) {
        super(0, false);
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof um3) && this.c == ((um3) obj).c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.c));
    }
}
