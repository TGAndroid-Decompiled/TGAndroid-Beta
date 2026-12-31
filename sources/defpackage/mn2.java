package defpackage;

import j$.util.Objects;
public final class mn2 extends fp5 {
    public final String b;
    public final String c;
    public final String d;

    public mn2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mn2.class == obj.getClass()) {
                mn2 mn2Var = (mn2) obj;
                if (this.c.equals(mn2Var.c) && this.b.equals(mn2Var.b) && Objects.equals(this.d, mn2Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int k = os2.k(os2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return k + i;
    }

    @Override
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
