package defpackage;

import java.util.Arrays;
public final class reh {
    public final String a;
    public final String b;
    public final boolean c;

    public reh(String str, String str2, boolean z) {
        g4h.f(str);
        this.a = str;
        g4h.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof reh)) {
            return false;
        }
        reh rehVar = (reh) obj;
        if (a3h.a(this.a, rehVar.a) && a3h.a(this.b, rehVar.b) && a3h.a(null, null) && this.c == rehVar.c) {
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
        g4h.h(null);
        throw null;
    }
}
