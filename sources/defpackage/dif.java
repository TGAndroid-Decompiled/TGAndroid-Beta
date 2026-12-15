package defpackage;

import java.util.Arrays;
public final class dif {
    public final String a;
    public final String b;
    public final boolean c;

    public dif(String str, String str2, boolean z) {
        z6f.f(str);
        this.a = str;
        z6f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dif)) {
            return false;
        }
        dif difVar = (dif) obj;
        if (x5f.a(this.a, difVar.a) && x5f.a(this.b, difVar.b) && x5f.a(null, null) && this.c == difVar.c) {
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
        z6f.h(null);
        throw null;
    }
}
