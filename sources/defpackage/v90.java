package defpackage;

import java.util.List;
public final class v90 extends i13 {
    public final String a;
    public final String b;
    public final List c;
    public final i13 d;
    public final int e;

    public v90(String str, String str2, List list, i13 i13Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = i13Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i13) {
            v90 v90Var = (v90) ((i13) obj);
            if (this.a.equals(v90Var.a)) {
                String str = v90Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(v90Var.c)) {
                        i13 i13Var = v90Var.d;
                        i13 i13Var2 = this.d;
                        if (i13Var2 != null ? i13Var2.equals(i13Var) : i13Var == null) {
                            if (this.e == v90Var.e) {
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
        i13 i13Var = this.d;
        if (i13Var != null) {
            i = i13Var.hashCode();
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
        return cn9.l(sb, this.e, "}");
    }
}
