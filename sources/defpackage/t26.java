package defpackage;

import j$.util.Objects;
public final class t26 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = gic.a;
        c = "0";
        d = "1";
    }

    public t26(String str, String str2) {
        this.a = gic.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t26.class == obj.getClass()) {
            t26 t26Var = (t26) obj;
            if (Objects.equals(this.a, t26Var.a) && Objects.equals(this.b, t26Var.b)) {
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
        return z00.k(sb, this.b, "' }");
    }
}
