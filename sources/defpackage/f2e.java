package defpackage;

import java.util.Arrays;
public final class f2e {
    public final a6f a;
    public final Boolean b;
    public final naf c;

    public f2e(g0e g0eVar) {
        this.a = (a6f) g0eVar.b;
        this.b = (Boolean) g0eVar.c;
        this.c = (naf) g0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f2e)) {
            return false;
        }
        f2e f2eVar = (f2e) obj;
        if (o3f.a(this.a, f2eVar.a) && o3f.a(this.b, f2eVar.b) && o3f.a(null, null) && o3f.a(this.c, f2eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
