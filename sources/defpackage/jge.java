package defpackage;

import java.util.Arrays;
public final class jge {
    public final dkf a;
    public final Boolean b;
    public final oof c;

    public jge(x3e x3eVar) {
        this.a = (dkf) x3eVar.b;
        this.b = (Boolean) x3eVar.c;
        this.c = (oof) x3eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jge)) {
            return false;
        }
        jge jgeVar = (jge) obj;
        if (lif.a(this.a, jgeVar.a) && lif.a(this.b, jgeVar.b) && lif.a(null, null) && lif.a(this.c, jgeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
