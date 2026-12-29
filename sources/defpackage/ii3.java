package defpackage;
public final class ii3 {
    public static final ii3 c = new ii3(new Object());
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = lbf.a;
        d = "1";
        e = "2";
    }

    public ii3(lo7 lo7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ii3) {
                ii3 ii3Var = (ii3) obj;
                if (this.a == ii3Var.a && this.b == ii3Var.b) {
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
