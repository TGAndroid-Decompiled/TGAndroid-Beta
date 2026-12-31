package defpackage;

import j$.util.Objects;
import java.util.Locale;
public final class rqa {
    public final long a;
    public final long b;
    public final int c;

    public rqa(long j, int i, long j2) {
        boolean z;
        if (j < j2) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rqa.class == obj.getClass()) {
            rqa rqaVar = (rqa) obj;
            if (this.a == rqaVar.a && this.b == rqaVar.b && this.c == rqaVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        String str = pjf.a;
        Locale locale = Locale.US;
        StringBuilder o = qp8.o(this.a, "Segment: startTimeMs=", ", endTimeMs=");
        o.append(this.b);
        o.append(", speedDivisor=");
        o.append(this.c);
        return o.toString();
    }
}
