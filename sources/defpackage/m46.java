package defpackage;

import j$.util.Objects;
public final class m46 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = nkc.a;
        c = "0";
        d = "1";
    }

    public m46(String str, String str2) {
        this.a = nkc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m46.class == obj.getClass()) {
            m46 m46Var = (m46) obj;
            if (Objects.equals(this.a, m46Var.a) && Objects.equals(this.b, m46Var.b)) {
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
        return j10.k(sb, this.b, "' }");
    }
}
