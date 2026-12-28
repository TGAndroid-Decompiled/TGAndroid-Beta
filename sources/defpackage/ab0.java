package defpackage;

import java.util.List;
public final class ab0 extends h13 {
    public final String a;
    public final String b;
    public final List c;
    public final h13 d;
    public final int e;

    public ab0(String str, String str2, List list, h13 h13Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = h13Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h13) {
            ab0 ab0Var = (ab0) ((h13) obj);
            if (this.a.equals(ab0Var.a)) {
                String str = ab0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(ab0Var.c)) {
                        h13 h13Var = ab0Var.d;
                        h13 h13Var2 = this.d;
                        if (h13Var2 != null ? h13Var2.equals(h13Var) : h13Var == null) {
                            if (this.e == ab0Var.e) {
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
        h13 h13Var = this.d;
        if (h13Var != null) {
            i = h13Var.hashCode();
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
        return emb.k(sb, this.e, "}");
    }
}
