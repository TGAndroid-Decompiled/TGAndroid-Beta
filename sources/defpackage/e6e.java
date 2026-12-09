package defpackage;

import java.util.Arrays;
public final class e6e {
    public final ijf a;
    public final Boolean b;
    public final jqf c;

    public e6e(z0e z0eVar) {
        this.a = (ijf) z0eVar.b;
        this.b = (Boolean) z0eVar.c;
        this.c = (jqf) z0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e6e)) {
            return false;
        }
        e6e e6eVar = (e6e) obj;
        if (m4f.a(this.a, e6eVar.a) && m4f.a(this.b, e6eVar.b) && m4f.a(null, null) && m4f.a(this.c, e6eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
