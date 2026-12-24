package defpackage;

import java.util.Map;
public final class c84 {
    public final String a;
    public final long b;
    public final Map c;

    public c84(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c84) {
                c84 c84Var = (c84) obj;
                if (!this.a.equals(c84Var.a) || this.b != c84Var.b || !ry5.a(this.c, c84Var.c)) {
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
