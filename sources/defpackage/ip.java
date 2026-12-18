package defpackage;

import java.util.Arrays;
public final class ip {
    public final int a;
    public final bp b;
    public final yo c;
    public final String d;

    public ip(bp bpVar, yo yoVar, String str) {
        this.b = bpVar;
        this.c = yoVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{bpVar, yoVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ip)) {
            return false;
        }
        ip ipVar = (ip) obj;
        if (!ghf.a(this.b, ipVar.b) || !ghf.a(this.c, ipVar.c) || !ghf.a(this.d, ipVar.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.a;
    }
}
