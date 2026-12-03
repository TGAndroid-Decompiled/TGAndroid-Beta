package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class fta {
    public final long a;
    public final long b;
    public final int c;

    public fta(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fta.class == obj.getClass()) {
            fta ftaVar = (fta) obj;
            if (this.a == ftaVar.a && this.b == ftaVar.b && this.c == ftaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = hic.a;
        Locale locale = Locale.US;
        StringBuilder o = op8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
