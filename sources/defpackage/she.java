package defpackage;

import java.util.Arrays;
public final class she {
    public final mlf a;
    public final Boolean b;
    public final xpf c;

    public she(g5e g5eVar) {
        this.a = (mlf) g5eVar.b;
        this.b = (Boolean) g5eVar.c;
        this.c = (xpf) g5eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof she)) {
            return false;
        }
        she sheVar = (she) obj;
        if (tjf.a(this.a, sheVar.a) && tjf.a(this.b, sheVar.b) && tjf.a(null, null) && tjf.a(this.c, sheVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
