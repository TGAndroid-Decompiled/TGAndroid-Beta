package defpackage;

import java.util.Arrays;
public final class agf {
    public final String a;
    public final String b;
    public final boolean c;

    public agf(String str, String str2, boolean z) {
        r4f.f(str);
        this.a = str;
        r4f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agf)) {
            return false;
        }
        agf agfVar = (agf) obj;
        if (o3f.a(this.a, agfVar.a) && o3f.a(this.b, agfVar.b) && o3f.a(null, null) && this.c == agfVar.c) {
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
        r4f.h(null);
        throw null;
    }
}
