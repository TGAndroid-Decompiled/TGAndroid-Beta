package defpackage;

import java.util.Map;
public final class ic4 {
    public final String a;
    public final long b;
    public final Map c;

    public ic4(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ic4) {
                ic4 ic4Var = (ic4) obj;
                if (!this.a.equals(ic4Var.a) || this.b != ic4Var.b || !q46.a(this.c, ic4Var.c)) {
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
