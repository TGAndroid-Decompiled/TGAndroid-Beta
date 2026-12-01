package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class lsa {
    public final long a;
    public final long b;
    public final int c;

    public lsa(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lsa.class == obj.getClass()) {
            lsa lsaVar = (lsa) obj;
            if (this.a == lsaVar.a && this.b == lsaVar.b && this.c == lsaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = jhc.a;
        Locale locale = Locale.US;
        StringBuilder o = yo8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
