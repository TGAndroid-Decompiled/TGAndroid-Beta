package defpackage;

import java.util.List;
public final class ha0 extends a23 {
    public final String a;
    public final String b;
    public final List c;
    public final a23 d;
    public final int e;

    public ha0(String str, String str2, List list, a23 a23Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = a23Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a23) {
            ha0 ha0Var = (ha0) ((a23) obj);
            if (this.a.equals(ha0Var.a)) {
                String str = ha0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(ha0Var.c)) {
                        a23 a23Var = ha0Var.d;
                        a23 a23Var2 = this.d;
                        if (a23Var2 != null ? a23Var2.equals(a23Var) : a23Var == null) {
                            if (this.e == ha0Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.a.hashCode() ^ 1000003) * 1000003;
        int i = 0;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.c.hashCode()) * 1000003;
        a23 a23Var = this.d;
        if (a23Var != null) {
            i = a23Var.hashCode();
        }
        return ((hashCode3 ^ i) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return nu9.l(sb, this.e, "}");
    }
}
