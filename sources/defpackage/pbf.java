package defpackage;

import java.util.Arrays;
public final class pbf {
    public final mbf a;
    public final Integer b;

    public pbf(nmb nmbVar) {
        this.a = (mbf) nmbVar.b;
        this.b = (Integer) nmbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pbf)) {
            return false;
        }
        pbf pbfVar = (pbf) obj;
        if (fye.a(this.a, pbfVar.a) && fye.a(this.b, pbfVar.b) && fye.a(null, null) && fye.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
