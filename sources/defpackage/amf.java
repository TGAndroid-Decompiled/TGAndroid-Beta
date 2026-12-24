package defpackage;

import java.util.Arrays;
public final class amf {
    public final String a;
    public final String b;
    public final boolean c;

    public amf(String str, String str2, boolean z) {
        saf.f(str);
        this.a = str;
        saf.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof amf)) {
            return false;
        }
        amf amfVar = (amf) obj;
        if (p9f.a(this.a, amfVar.a) && p9f.a(this.b, amfVar.b) && p9f.a(null, null) && this.c == amfVar.c) {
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
        saf.h(null);
        throw null;
    }
}
