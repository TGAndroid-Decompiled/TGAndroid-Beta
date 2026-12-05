package defpackage;

import java.util.Collections;
import java.util.List;
public final class l9c {
    public static final String c;
    public static final String d;
    public final f9c a;
    public final rs5 b;

    static {
        String str = wjc.a;
        c = "0";
        d = "1";
    }

    public l9c(f9c f9cVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= f9cVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = f9cVar;
        this.b = rs5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l9c.class == obj.getClass()) {
            l9c l9cVar = (l9c) obj;
            if (this.a.equals(l9cVar.a) && this.b.equals(l9cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public l9c(f9c f9cVar, int i) {
        this(f9cVar, rs5.u(Integer.valueOf(i)));
    }
}
