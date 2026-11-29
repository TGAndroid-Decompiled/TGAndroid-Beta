package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class iqa {
    public final long a;
    public final long b;
    public final int c;

    public iqa(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && iqa.class == obj.getClass()) {
            iqa iqaVar = (iqa) obj;
            if (this.a == iqaVar.a && this.b == iqaVar.b && this.c == iqaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = ifc.a;
        Locale locale = Locale.US;
        StringBuilder o = um8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
