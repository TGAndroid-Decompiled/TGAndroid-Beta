package defpackage;

import java.util.Collections;
import java.util.List;
public final class fcc {
    public static final String c;
    public static final String d;
    public final zbc a;
    public final yu5 b;

    static {
        String str = nmc.a;
        c = "0";
        d = "1";
    }

    public fcc(zbc zbcVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= zbcVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = zbcVar;
        this.b = yu5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fcc.class == obj.getClass()) {
            fcc fccVar = (fcc) obj;
            if (this.a.equals(fccVar.a) && this.b.equals(fccVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public fcc(zbc zbcVar, int i) {
        this(zbcVar, yu5.u(Integer.valueOf(i)));
    }
}
