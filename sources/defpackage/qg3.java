package defpackage;
public final class qg3 {
    public static final qg3 c = new qg3(new fk7((byte) 19));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = pjf.a;
        d = "1";
        e = "2";
    }

    public qg3(fk7 fk7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qg3) {
                qg3 qg3Var = (qg3) obj;
                if (this.a == qg3Var.a && this.b == qg3Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
