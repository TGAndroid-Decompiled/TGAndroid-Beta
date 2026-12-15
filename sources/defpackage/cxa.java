package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class cxa {
    public final long a;
    public final long b;
    public final int c;

    public cxa(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        m7f.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cxa.class == obj.getClass()) {
            cxa cxaVar = (cxa) obj;
            if (this.a == cxaVar.a && this.b == cxaVar.b && this.c == cxaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = pmc.a;
        Locale locale = Locale.US;
        StringBuilder o = dt8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
