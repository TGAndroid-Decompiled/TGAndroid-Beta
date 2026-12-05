package defpackage;

import java.util.Arrays;
public final class g5e {
    public final jif a;
    public final Boolean b;
    public final kpf c;

    public g5e(c0e c0eVar) {
        this.a = (jif) c0eVar.b;
        this.b = (Boolean) c0eVar.c;
        this.c = (kpf) c0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g5e)) {
            return false;
        }
        g5e g5eVar = (g5e) obj;
        if (k3f.a(this.a, g5eVar.a) && k3f.a(this.b, g5eVar.b) && k3f.a(null, null) && k3f.a(this.c, g5eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
