package defpackage;

import java.util.Map;
public final class m64 {
    public final String a;
    public final long b;
    public final Map c;

    public m64(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof m64) {
                m64 m64Var = (m64) obj;
                if (!this.a.equals(m64Var.a) || this.b != m64Var.b || !uu5.a(this.c, m64Var.c)) {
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
