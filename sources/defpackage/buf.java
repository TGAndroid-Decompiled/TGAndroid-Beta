package defpackage;

import java.util.Arrays;
public final class buf {
    public final String a;
    public final String b;
    public final boolean c;

    public buf(String str, String str2, boolean z) {
        rjf.f(str);
        this.a = str;
        rjf.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof buf)) {
            return false;
        }
        buf bufVar = (buf) obj;
        if (lif.a(this.a, bufVar.a) && lif.a(this.b, bufVar.b) && lif.a(null, null) && this.c == bufVar.c) {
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
        rjf.h(null);
        throw null;
    }
}
