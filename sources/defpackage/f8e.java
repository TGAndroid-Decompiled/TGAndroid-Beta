package defpackage;

import java.util.Arrays;
public final class f8e {
    public final acf a;
    public final Boolean b;
    public final mgf c;

    public f8e(b0e b0eVar) {
        this.a = (acf) b0eVar.b;
        this.b = (Boolean) b0eVar.c;
        this.c = (mgf) b0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f8e)) {
            return false;
        }
        f8e f8eVar = (f8e) obj;
        if (o9f.a(this.a, f8eVar.a) && o9f.a(this.b, f8eVar.b) && o9f.a(null, null) && o9f.a(this.c, f8eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
