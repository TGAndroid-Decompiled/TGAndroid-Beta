package defpackage;

import j$.util.Objects;
public final class sa6 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ovc.a;
        c = "0";
        d = "1";
    }

    public sa6(String str, String str2) {
        this.a = ovc.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sa6.class == obj.getClass()) {
            sa6 sa6Var = (sa6) obj;
            if (Objects.equals(this.a, sa6Var.a) && Objects.equals(this.b, sa6Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.b.hashCode() * 31;
        String str = this.a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return hashCode + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ lang=");
        sb.append(this.a);
        sb.append(", '");
        return y40.k(sb, this.b, "' }");
    }
}
