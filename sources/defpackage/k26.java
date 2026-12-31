package defpackage;

import j$.util.Objects;
public final class k26 {
    public static final String c;
    public static final String d;
    public final String a;
    public final String b;

    static {
        String str = pjf.a;
        c = "0";
        d = "1";
    }

    public k26(String str, String str2) {
        this.a = pjf.Y(str);
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k26.class == obj.getClass()) {
            k26 k26Var = (k26) obj;
            if (Objects.equals(this.a, k26Var.a) && Objects.equals(this.b, k26Var.b)) {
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
        return c50.k(sb, this.b, "' }");
    }
}
