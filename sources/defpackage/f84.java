package defpackage;

import java.util.Map;
public final class f84 {
    public final String a;
    public final long b;
    public final Map c;

    public f84(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof f84) {
                f84 f84Var = (f84) obj;
                if (!this.a.equals(f84Var.a) || this.b != f84Var.b || !gy5.a(this.c, f84Var.c)) {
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
