package defpackage;

import java.util.Arrays;
public final class o2h {
    public final g6i a;
    public final Boolean b;
    public final sai c;

    public o2h(qqf qqfVar) {
        this.a = (g6i) qqfVar.b;
        this.b = (Boolean) qqfVar.c;
        this.c = (sai) qqfVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o2h)) {
            return false;
        }
        o2h o2hVar = (o2h) obj;
        if (t5i.a(this.a, o2hVar.a) && t5i.a(this.b, o2hVar.b) && t5i.a(null, null) && t5i.a(this.c, o2hVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
