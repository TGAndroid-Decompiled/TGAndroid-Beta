package defpackage;

import java.util.List;
public final class sb0 extends i43 {
    public final String a;
    public final String b;
    public final List c;
    public final i43 d;
    public final int e;

    public sb0(String str, String str2, List list, i43 i43Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = i43Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i43) {
            sb0 sb0Var = (sb0) ((i43) obj);
            if (this.a.equals(sb0Var.a)) {
                String str = sb0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(sb0Var.c)) {
                        i43 i43Var = sb0Var.d;
                        i43 i43Var2 = this.d;
                        if (i43Var2 != null ? i43Var2.equals(i43Var) : i43Var == null) {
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
        i43 i43Var = this.d;
        if (i43Var != null) {
            i = i43Var.hashCode();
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
        return bxb.j(sb, this.e, "}");
    }
}
