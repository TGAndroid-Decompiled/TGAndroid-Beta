package defpackage;

import java.util.Map;
public final class i74 {
    public final String a;
    public final long b;
    public final Map c;

    public i74(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i74) {
                i74 i74Var = (i74) obj;
                if (!this.a.equals(i74Var.a) || this.b != i74Var.b || !qv5.a(this.c, i74Var.c)) {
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
