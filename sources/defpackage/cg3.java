package defpackage;

import j$.util.Objects;
public final class cg3 {
    public final String a;
    public final String b;
    public final String c;

    public cg3(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cg3.class == obj.getClass()) {
            cg3 cg3Var = (cg3) obj;
            if (Objects.equals(this.a, cg3Var.a) && Objects.equals(this.b, cg3Var.b) && Objects.equals(this.c, cg3Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() * 31;
        int i2 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = (hashCode + i) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }
}
