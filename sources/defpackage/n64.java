package defpackage;

import java.util.Map;
public final class n64 {
    public final String a;
    public final long b;
    public final Map c;

    public n64(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n64) {
                n64 n64Var = (n64) obj;
                if (!this.a.equals(n64Var.a) || this.b != n64Var.b || !vu5.a(this.c, n64Var.c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.b;
        return this.c.hashCode() + (((this.a.hashCode() * 31) + ((int) (j ^ (j >>> 32)))) * 31);
    }

    public final String toString() {
        return "EventMetadata(sessionId=" + this.a + ", timestamp=" + this.b + ", additionalCustomKeys=" + this.c + ')';
    }
}
