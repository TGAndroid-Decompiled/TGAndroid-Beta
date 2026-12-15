package defpackage;

import java.util.Arrays;
public final class l6f {
    public final b6f a;
    public final Integer b;

    public l6f(fza fzaVar) {
        this.a = (b6f) fzaVar.b;
        this.b = (Integer) fzaVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l6f)) {
            return false;
        }
        l6f l6fVar = (l6f) obj;
        if (j6f.a(this.a, l6fVar.a) && j6f.a(this.b, l6fVar.b) && j6f.a(null, null) && j6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
