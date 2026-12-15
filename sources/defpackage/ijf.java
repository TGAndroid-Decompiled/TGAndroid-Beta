package defpackage;

import java.util.Arrays;
public final class ijf {
    public final fjf a;
    public final Integer b;

    public ijf(sgc sgcVar) {
        this.a = (fjf) sgcVar.b;
        this.b = (Integer) sgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ijf)) {
            return false;
        }
        ijf ijfVar = (ijf) obj;
        if (j6f.a(this.a, ijfVar.a) && j6f.a(this.b, ijfVar.b) && j6f.a(null, null) && j6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
