package defpackage;

import java.util.Arrays;
public final class to {
    public final int a;
    public final mo b;
    public final jo c;
    public final String d;

    public to(mo moVar, jo joVar, String str) {
        this.b = moVar;
        this.c = joVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{moVar, joVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof to)) {
            return false;
        }
        to toVar = (to) obj;
        if (!p1f.a(this.b, toVar.b) || !p1f.a(this.c, toVar.c) || !p1f.a(this.d, toVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
