package defpackage;

import java.util.Arrays;
public final class dcf {
    public final String a;
    public final String b;
    public final boolean c;

    public dcf(String str, String str2, boolean z) {
        r0f.f(str);
        this.a = str;
        r0f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dcf)) {
            return false;
        }
        dcf dcfVar = (dcf) obj;
        if (nze.a(this.a, dcfVar.a) && nze.a(this.b, dcfVar.b) && nze.a(null, null) && this.c == dcfVar.c) {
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
        r0f.h(null);
        throw null;
    }
}
