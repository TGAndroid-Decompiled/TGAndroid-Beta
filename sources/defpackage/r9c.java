package defpackage;

import java.util.Collections;
import java.util.List;
public final class r9c {
    public static final String c;
    public static final String d;
    public final l9c a;
    public final ys5 b;

    static {
        String str = dkc.a;
        c = "0";
        d = "1";
    }

    public r9c(l9c l9cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= l9cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = l9cVar;
        this.b = ys5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r9c.class == obj.getClass()) {
            r9c r9cVar = (r9c) obj;
            if (this.a.equals(r9cVar.a) && this.b.equals(r9cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public r9c(l9c l9cVar, int i) {
        this(l9cVar, ys5.u(Integer.valueOf(i)));
    }
}
