package defpackage;

import j$.util.Objects;
public final class jj5 {
    public final np4 a;
    public final String b;
    public final String c;

    public jj5(np4 np4Var, String str, String str2) {
        mp4 a = np4Var.a();
        a.a = null;
        a.l = null;
        this.a = new np4(a);
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jj5) {
                jj5 jj5Var = (jj5) obj;
                if (this.a.equals(jj5Var.a) && Objects.equals(this.b, jj5Var.b) && Objects.equals(this.c, jj5Var.c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
