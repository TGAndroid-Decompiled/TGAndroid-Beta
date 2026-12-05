package defpackage;

import java.util.Arrays;
public final class a2e {
    public final w5f a;
    public final Boolean b;
    public final haf c;

    public a2e(c0e c0eVar) {
        this.a = (w5f) c0eVar.b;
        this.b = (Boolean) c0eVar.c;
        this.c = (haf) c0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a2e)) {
            return false;
        }
        a2e a2eVar = (a2e) obj;
        if (k3f.a(this.a, a2eVar.a) && k3f.a(this.b, a2eVar.b) && k3f.a(null, null) && k3f.a(this.c, a2eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
