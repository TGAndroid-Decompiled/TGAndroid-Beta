package defpackage;

import java.util.Arrays;
public final class bib {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public bib(j00 j00Var) {
        this.a = j00Var.a;
        this.b = j00Var.b;
        this.c = j00Var.c;
    }

    public final tlf a() {
        km2 km2Var = new km2((byte) 22, false);
        Boolean bool = Boolean.FALSE;
        km2Var.b = bool;
        km2Var.c = Boolean.valueOf(this.a);
        km2Var.d = Boolean.valueOf(this.b);
        km2Var.e = bool;
        km2Var.f = Boolean.valueOf(this.c);
        return new tlf(km2Var);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof bib) {
                bib bibVar = (bib) obj;
                if (this.a == bibVar.a && this.b == bibVar.b && this.c == bibVar.c && nze.a(null, null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean valueOf2 = Boolean.valueOf(this.b);
        Boolean valueOf3 = Boolean.valueOf(this.c);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{bool, valueOf, valueOf2, bool, valueOf3, null});
    }
}
