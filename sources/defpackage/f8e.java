package defpackage;

import java.util.Arrays;
public final class f8e {
    public final bcf a;
    public final Boolean b;
    public final ngf c;

    public f8e(b0e b0eVar) {
        this.a = (bcf) b0eVar.b;
        this.b = (Boolean) b0eVar.c;
        this.c = (ngf) b0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f8e)) {
            return false;
        }
        f8e f8eVar = (f8e) obj;
        if (p9f.a(this.a, f8eVar.a) && p9f.a(this.b, f8eVar.b) && p9f.a(null, null) && p9f.a(this.c, f8eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
