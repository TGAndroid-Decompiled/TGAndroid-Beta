package defpackage;

import java.util.Arrays;
public final class v4e {
    public final q8f a;
    public final Boolean b;
    public final cdf c;

    public v4e(byd bydVar) {
        this.a = (q8f) bydVar.b;
        this.b = (Boolean) bydVar.c;
        this.c = (cdf) bydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v4e)) {
            return false;
        }
        v4e v4eVar = (v4e) obj;
        if (j6f.a(this.a, v4eVar.a) && j6f.a(this.b, v4eVar.b) && j6f.a(null, null) && j6f.a(this.c, v4eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
