package defpackage;

import java.util.Collections;
import java.util.List;
public final class g0f {
    public static final String c;
    public static final String d;
    public final a0f a;
    public final fv5 b;

    static {
        String str = lbf.a;
        c = "0";
        d = "1";
    }

    public g0f(a0f a0fVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= a0fVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = a0fVar;
        this.b = fv5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g0f.class == obj.getClass()) {
            g0f g0fVar = (g0f) obj;
            if (this.a.equals(g0fVar.a) && this.b.equals(g0fVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public g0f(a0f a0fVar, int i) {
        this(a0fVar, fv5.u(Integer.valueOf(i)));
    }
}
