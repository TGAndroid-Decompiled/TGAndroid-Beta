package defpackage;

import java.util.Collections;
import java.util.List;
public final class nlc {
    public static final String c;
    public static final String d;
    public final hlc a;
    public final x06 b;

    static {
        String str = swc.a;
        c = "0";
        d = "1";
    }

    public nlc(hlc hlcVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= hlcVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = hlcVar;
        this.b = x06.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nlc.class == obj.getClass()) {
            nlc nlcVar = (nlc) obj;
            if (this.a.equals(nlcVar.a) && this.b.equals(nlcVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public nlc(hlc hlcVar, int i) {
        this(hlcVar, x06.u(Integer.valueOf(i)));
    }
}
