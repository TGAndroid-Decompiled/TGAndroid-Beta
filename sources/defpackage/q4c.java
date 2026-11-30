package defpackage;

import java.util.Collections;
import java.util.List;
public final class q4c {
    public static final String c;
    public static final String d;
    public final k4c a;
    public final op5 b;

    static {
        String str = xec.a;
        c = "0";
        d = "1";
    }

    public q4c(k4c k4cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= k4cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = k4cVar;
        this.b = op5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q4c.class == obj.getClass()) {
            q4c q4cVar = (q4c) obj;
            if (this.a.equals(q4cVar.a) && this.b.equals(q4cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public q4c(k4c k4cVar, int i) {
        this(k4cVar, op5.u(Integer.valueOf(i)));
    }
}
