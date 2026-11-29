package defpackage;

import java.util.Map;
public final class k64 {
    public final String a;
    public final long b;
    public final Map c;

    public k64(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof k64) {
                k64 k64Var = (k64) obj;
                if (!this.a.equals(k64Var.a) || this.b != k64Var.b || !pt5.a(this.c, k64Var.c)) {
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
