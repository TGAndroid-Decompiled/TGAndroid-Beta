package defpackage;

import java.util.Arrays;
public final class s5i {
    public final p5i a;
    public final Integer b;

    public s5i(uyh uyhVar) {
        this.a = (p5i) uyhVar.a;
        this.b = (Integer) uyhVar.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s5i)) {
            return false;
        }
        s5i s5iVar = (s5i) obj;
        if (tth.a(this.a, s5iVar.a) && tth.a(this.b, s5iVar.b) && tth.a(null, null) && tth.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
