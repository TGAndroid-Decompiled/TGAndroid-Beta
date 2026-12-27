package defpackage;

import j$.util.Objects;
public final class sb6 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = ghe.a;
        c = "0";
        d = "1";
    }

    public sb6(String str, String str2) {
        this.a = ghe.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sb6.class == obj.getClass()) {
            sb6 sb6Var = (sb6) obj;
            if (Objects.equals(this.a, sb6Var.a) && Objects.equals(this.b, sb6Var.b)) {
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
        return w50.k(sb, this.b, "' }");
    }
}
