package defpackage;

import java.util.Arrays;
public final class laf {
    public final String a;
    public final String b;
    public final boolean c;

    public laf(String str, String str2, boolean z) {
        vye.f(str);
        this.a = str;
        vye.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof laf)) {
            return false;
        }
        laf lafVar = (laf) obj;
        if (txe.a(this.a, lafVar.a) && txe.a(this.b, lafVar.b) && txe.a(null, null) && this.c == lafVar.c) {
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
        vye.h(null);
        throw null;
    }
}
