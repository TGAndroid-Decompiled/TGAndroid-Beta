package defpackage;

import java.util.Map;
public final class r54 {
    public final String a;
    public final long b;
    public final Map c;

    public r54(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r54) {
                r54 r54Var = (r54) obj;
                if (!this.a.equals(r54Var.a) || this.b != r54Var.b || !xt5.a(this.c, r54Var.c)) {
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
