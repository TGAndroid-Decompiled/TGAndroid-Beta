package defpackage;

import java.util.Collections;
import java.util.List;
public final class jcc {
    public static final String c;
    public static final String d;
    public final dcc a;
    public final bv5 b;

    static {
        String str = smc.a;
        c = "0";
        d = "1";
    }

    public jcc(dcc dccVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= dccVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = dccVar;
        this.b = bv5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jcc.class == obj.getClass()) {
            jcc jccVar = (jcc) obj;
            if (this.a.equals(jccVar.a) && this.b.equals(jccVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public jcc(dcc dccVar, int i) {
        this(dccVar, bv5.u(Integer.valueOf(i)));
    }
}
