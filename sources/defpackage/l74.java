package defpackage;

import java.util.Map;
public final class l74 {
    public final String a;
    public final long b;
    public final Map c;

    public l74(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l74) {
                l74 l74Var = (l74) obj;
                if (!this.a.equals(l74Var.a) || this.b != l74Var.b || !dw5.a(this.c, l74Var.c)) {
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
