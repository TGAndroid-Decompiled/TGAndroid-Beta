package defpackage;

import java.util.Arrays;
public final class vdf {
    public final sdf a;
    public final Integer b;

    public vdf(mob mobVar) {
        this.a = (sdf) mobVar.b;
        this.b = (Integer) mobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vdf)) {
            return false;
        }
        vdf vdfVar = (vdf) obj;
        if (o0f.a(this.a, vdfVar.a) && o0f.a(this.b, vdfVar.b) && o0f.a(null, null) && o0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
