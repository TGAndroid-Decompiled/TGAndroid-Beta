package defpackage;

import j$.util.Objects;
public final class bn7 {
    public long a;
    public long b;

    public static bn7 a(long j, long j2) {
        ?? obj = new Object();
        obj.a = j;
        obj.b = j2;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bn7.class == obj.getClass()) {
            bn7 bn7Var = (bn7) obj;
            if (this.a == bn7Var.a && this.b == bn7Var.b) {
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
