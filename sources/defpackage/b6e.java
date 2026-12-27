package defpackage;

import java.util.Collections;
import java.util.List;
public final class b6e {
    public static final String c;
    public static final String d;
    public final v5e a;
    public final t06 b;

    static {
        String str = ghe.a;
        c = "0";
        d = "1";
    }

    public b6e(v5e v5eVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= v5eVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = v5eVar;
        this.b = t06.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b6e.class == obj.getClass()) {
            b6e b6eVar = (b6e) obj;
            if (this.a.equals(b6eVar.a) && this.b.equals(b6eVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public b6e(v5e v5eVar, int i) {
        this(v5eVar, t06.u(Integer.valueOf(i)));
    }
}
