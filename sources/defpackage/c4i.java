package defpackage;

import java.util.Arrays;
public final class c4i {
    public final s3i a;
    public final Integer b;

    public c4i(rpg rpgVar) {
        this.a = (s3i) rpgVar.b;
        this.b = (Integer) rpgVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c4i)) {
            return false;
        }
        c4i c4iVar = (c4i) obj;
        if (t5i.a(this.a, c4iVar.a) && t5i.a(this.b, c4iVar.b) && t5i.a(null, null) && t5i.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
