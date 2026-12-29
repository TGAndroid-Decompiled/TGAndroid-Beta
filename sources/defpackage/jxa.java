package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class jxa {
    public final long a;
    public final long b;
    public final int c;

    public jxa(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jxa.class == obj.getClass()) {
            jxa jxaVar = (jxa) obj;
            if (this.a == jxaVar.a && this.b == jxaVar.b && this.c == jxaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = lbf.a;
        Locale locale = Locale.US;
        StringBuilder o = nu8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
