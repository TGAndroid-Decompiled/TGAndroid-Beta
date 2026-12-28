package defpackage;

import j$.util.Objects;
public final class u56 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = t7f.a;
        c = "0";
        d = "1";
    }

    public u56(String str, String str2) {
        this.a = t7f.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u56.class == obj.getClass()) {
            u56 u56Var = (u56) obj;
            if (Objects.equals(this.a, u56Var.a) && Objects.equals(this.b, u56Var.b)) {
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
        return h50.k(sb, this.b, "' }");
    }
}
