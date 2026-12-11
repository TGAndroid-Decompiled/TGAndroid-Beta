package defpackage;

import java.util.Map;
public final class o74 {
    public final String a;
    public final long b;
    public final Map c;

    public o74(String str, long j, Map map) {
        map.getClass();
        this.a = str;
        this.b = j;
        this.c = map;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o74) {
                o74 o74Var = (o74) obj;
                if (!this.a.equals(o74Var.a) || this.b != o74Var.b || !fx5.a(this.c, o74Var.c)) {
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
