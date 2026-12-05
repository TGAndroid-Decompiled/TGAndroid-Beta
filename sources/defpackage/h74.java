package defpackage;

import java.util.Map;
public final class h74 {
    public final String a;
    public final long b;
    public final Map c;

    public h74(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h74) {
                h74 h74Var = (h74) obj;
                if (!this.a.equals(h74Var.a) || this.b != h74Var.b || !yv5.a(this.c, h74Var.c)) {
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
