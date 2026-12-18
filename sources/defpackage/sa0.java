package defpackage;

import java.util.List;
public final class sa0 extends h33 {
    public final String a;
    public final String b;
    public final List c;
    public final h33 d;
    public final int e;

    public sa0(String str, String str2, List list, h33 h33Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = h33Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h33) {
            sa0 sa0Var = (sa0) ((h33) obj);
            if (this.a.equals(sa0Var.a)) {
                String str = sa0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(sa0Var.c)) {
                        h33 h33Var = sa0Var.d;
                        h33 h33Var2 = this.d;
                        if (h33Var2 != null ? h33Var2.equals(h33Var) : h33Var == null) {
                            if (this.e == sa0Var.e) {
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
        h33 h33Var = this.d;
        if (h33Var != null) {
            i = h33Var.hashCode();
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
        return cyb.h(sb, this.e, "}");
    }
}
