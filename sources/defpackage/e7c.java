package defpackage;

import java.util.Collections;
import java.util.List;
public final class e7c {
    public static final String c;
    public static final String d;
    public final y6c a;
    public final or5 b;

    static {
        String str = mhc.a;
        c = "0";
        d = "1";
    }

    public e7c(y6c y6cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= y6cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = y6cVar;
        this.b = or5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e7c.class == obj.getClass()) {
            e7c e7cVar = (e7c) obj;
            if (this.a.equals(e7cVar.a) && this.b.equals(e7cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public e7c(y6c y6cVar, int i) {
        this(y6cVar, or5.u(Integer.valueOf(i)));
    }
}
