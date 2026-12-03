package defpackage;

import j$.util.Objects;
public final class uo2 extends sp5 {
    public final String b;
    public final String c;
    public final String d;

    public uo2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && uo2.class == obj.getClass()) {
                uo2 uo2Var = (uo2) obj;
                if (this.c.equals(uo2Var.c) && this.b.equals(uo2Var.b) && Objects.equals(this.d, uo2Var.d)) {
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
        int i2 = zt2.i(zt2.i(527, 31, this.b), 31, this.c);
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
