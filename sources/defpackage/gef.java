package defpackage;

import java.util.Arrays;
public final class gef {
    public final String a;
    public final String b;
    public final boolean c;

    public gef(String str, String str2, boolean z) {
        v2f.f(str);
        this.a = str;
        v2f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gef)) {
            return false;
        }
        gef gefVar = (gef) obj;
        if (q1f.a(this.a, gefVar.a) && q1f.a(this.b, gefVar.b) && q1f.a(null, null) && this.c == gefVar.c) {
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
        v2f.h(null);
        throw null;
    }
}
