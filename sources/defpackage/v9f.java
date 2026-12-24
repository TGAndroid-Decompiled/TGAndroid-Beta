package defpackage;

import java.util.Arrays;
public final class v9f {
    public final l9f a;
    public final Integer b;

    public v9f(awb awbVar) {
        this.a = (l9f) awbVar.b;
        this.b = (Integer) awbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v9f)) {
            return false;
        }
        v9f v9fVar = (v9f) obj;
        if (o9f.a(this.a, v9fVar.a) && o9f.a(this.b, v9fVar.b) && o9f.a(null, null) && o9f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
