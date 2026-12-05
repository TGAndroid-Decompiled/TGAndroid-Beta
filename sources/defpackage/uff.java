package defpackage;

import java.util.Arrays;
public final class uff {
    public final String a;
    public final String b;
    public final boolean c;

    public uff(String str, String str2, boolean z) {
        n4f.f(str);
        this.a = str;
        n4f.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uff)) {
            return false;
        }
        uff uffVar = (uff) obj;
        if (k3f.a(this.a, uffVar.a) && k3f.a(this.b, uffVar.b) && k3f.a(null, null) && this.c == uffVar.c) {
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
        n4f.h(null);
        throw null;
    }
}
