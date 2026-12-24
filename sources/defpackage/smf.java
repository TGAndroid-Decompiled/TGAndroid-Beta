package defpackage;

import java.util.Arrays;
public final class smf {
    public final pmf a;
    public final Integer b;

    public smf(zob zobVar) {
        this.a = (pmf) zobVar.b;
        this.b = (Integer) zobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof smf)) {
            return false;
        }
        smf smfVar = (smf) obj;
        if (o9f.a(this.a, smfVar.a) && o9f.a(this.b, smfVar.b) && o9f.a(null, null) && o9f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
