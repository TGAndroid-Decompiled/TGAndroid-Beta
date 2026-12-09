package defpackage;

import java.util.List;
public final class ga0 extends s13 {
    public final String a;
    public final String b;
    public final List c;
    public final s13 d;
    public final int e;

    public ga0(String str, String str2, List list, s13 s13Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = s13Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s13) {
            ga0 ga0Var = (ga0) ((s13) obj);
            if (this.a.equals(ga0Var.a)) {
                String str = ga0Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(ga0Var.c)) {
                        s13 s13Var = ga0Var.d;
                        s13 s13Var2 = this.d;
                        if (s13Var2 != null ? s13Var2.equals(s13Var) : s13Var == null) {
                            if (this.e == ga0Var.e) {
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
        s13 s13Var = this.d;
        if (s13Var != null) {
            i = s13Var.hashCode();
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
        return op9.l(sb, this.e, "}");
    }
}
