package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class hra {
    public final long a;
    public final long b;
    public final int c;

    public hra(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hra.class == obj.getClass()) {
            hra hraVar = (hra) obj;
            if (this.a == hraVar.a && this.b == hraVar.b && this.c == hraVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = egc.a;
        Locale locale = Locale.US;
        StringBuilder o = tn8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
