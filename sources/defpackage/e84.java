package defpackage;

import java.util.Map;
public final class e84 {
    public final String a;
    public final long b;
    public final Map c;

    public e84(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e84) {
                e84 e84Var = (e84) obj;
                if (!this.a.equals(e84Var.a) || this.b != e84Var.b || !dy5.a(this.c, e84Var.c)) {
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
