package defpackage;

import java.util.Collections;
import java.util.List;
public final class o8f {
    public static final String c;
    public static final String d;
    public final i8f a;
    public final vr5 b;

    static {
        String str = pjf.a;
        c = "0";
        d = "1";
    }

    public o8f(i8f i8fVar, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= i8fVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = i8fVar;
        this.b = vr5.q(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o8f.class == obj.getClass()) {
            o8f o8fVar = (o8f) obj;
            if (this.a.equals(o8fVar.a) && this.b.equals(o8fVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public o8f(i8f i8fVar, int i) {
        this(i8fVar, vr5.u(Integer.valueOf(i)));
    }
}
