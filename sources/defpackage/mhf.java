package defpackage;

import java.util.Arrays;
public final class mhf {
    public final jhf a;
    public final Integer b;

    public mhf(vec vecVar) {
        this.a = (jhf) vecVar.b;
        this.b = (Integer) vecVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mhf)) {
            return false;
        }
        mhf mhfVar = (mhf) obj;
        if (m4f.a(this.a, mhfVar.a) && m4f.a(this.b, mhfVar.b) && m4f.a(null, null) && m4f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
