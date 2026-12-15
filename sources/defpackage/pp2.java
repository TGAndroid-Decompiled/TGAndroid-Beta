package defpackage;

import j$.util.Objects;
public final class pp2 extends es5 {
    public final String b;
    public final String c;
    public final String d;

    public pp2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pp2.class == obj.getClass()) {
                pp2 pp2Var = (pp2) obj;
                if (this.c.equals(pp2Var.c) && this.b.equals(pp2Var.b) && Objects.equals(this.d, pp2Var.d)) {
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
        int h = zu2.h(zu2.h(527, 31, this.b), 31, this.c);
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return h + i;
    }

    @Override
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
