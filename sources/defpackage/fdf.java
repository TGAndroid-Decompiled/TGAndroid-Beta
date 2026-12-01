package defpackage;

import java.util.Arrays;
public final class fdf {
    public final String a;
    public final String b;
    public final boolean c;

    public fdf(String str, String str2, boolean z) {
        w1f.f(str);
        this.a = str;
        w1f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fdf)) {
            return false;
        }
        fdf fdfVar = (fdf) obj;
        if (r0f.a(this.a, fdfVar.a) && r0f.a(this.b, fdfVar.b) && r0f.a(null, null) && this.c == fdfVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        w1f.h(null);
        throw null;
    }
}
