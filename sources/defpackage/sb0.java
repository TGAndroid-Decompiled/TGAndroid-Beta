package defpackage;

import java.util.List;
public final class sb0 extends k43 {
    public final String a;
    public final String b;
    public final List c;
    public final k43 d;
    public final int e;

    public sb0(String str, String str2, List list, k43 k43Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = k43Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k43) {
            sb0 sb0Var = (sb0) ((k43) obj);
            if (this.a.equals(sb0Var.a)) {
                String str = sb0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(sb0Var.c)) {
                        k43 k43Var = sb0Var.d;
                        k43 k43Var2 = this.d;
                        if (k43Var2 != null ? k43Var2.equals(k43Var) : k43Var == null) {
                            if (this.e == sb0Var.e) {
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
        k43 k43Var = this.d;
        if (k43Var != null) {
            i = k43Var.hashCode();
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
        return xyb.i(sb, this.e, "}");
    }
}
