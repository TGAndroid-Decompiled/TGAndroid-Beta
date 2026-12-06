package defpackage;

import j$.util.Objects;
public final class j36 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = dkc.a;
        c = "0";
        d = "1";
    }

    public j36(String str, String str2) {
        this.a = dkc.U(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j36.class == obj.getClass()) {
            j36 j36Var = (j36) obj;
            if (Objects.equals(this.a, j36Var.a) && Objects.equals(this.b, j36Var.b)) {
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
        return f10.k(sb, this.b, "' }");
    }
}
