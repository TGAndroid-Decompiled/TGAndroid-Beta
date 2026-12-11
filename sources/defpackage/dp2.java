package defpackage;

import j$.util.Objects;
public final class dp2 extends jr5 {
    public final String b;
    public final String c;
    public final String d;

    public dp2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && dp2.class == obj.getClass()) {
                dp2 dp2Var = (dp2) obj;
                if (this.c.equals(dp2Var.c) && this.b.equals(dp2Var.b) && Objects.equals(this.d, dp2Var.d)) {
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
        int i2 = ku2.i(ku2.i(527, 31, this.b), 31, this.c);
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }

    @Override
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
