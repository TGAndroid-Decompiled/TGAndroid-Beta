package defpackage;

import j$.util.Objects;
public final class ps7 {
    public long a;
    public long b;

    public static ps7 a(long j, long j2) {
        ?? obj = new Object();
        obj.a = j;
        obj.b = j2;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ps7.class == obj.getClass()) {
            ps7 ps7Var = (ps7) obj;
            if (this.a == ps7Var.a && this.b == ps7Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b));
    }

    public final String toString() {
        return "TopicKey{dialogId=" + this.a + ", topicId=" + this.b + '}';
    }
}
