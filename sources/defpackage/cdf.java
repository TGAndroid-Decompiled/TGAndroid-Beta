package defpackage;

import java.util.Arrays;
public final class cdf {
    public final String a;
    public final String b;
    public final boolean c;

    public cdf(String str, String str2, boolean z) {
        t1f.f(str);
        this.a = str;
        t1f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdf)) {
            return false;
        }
        cdf cdfVar = (cdf) obj;
        if (o0f.a(this.a, cdfVar.a) && o0f.a(this.b, cdfVar.b) && o0f.a(null, null) && this.c == cdfVar.c) {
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
        t1f.h(null);
        throw null;
    }
}
