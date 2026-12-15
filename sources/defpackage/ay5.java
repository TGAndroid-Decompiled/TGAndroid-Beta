package defpackage;
public final class ay5 extends hs5 {
    public final String b;
    public final String c;
    public final String d;

    public ay5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ay5.class == obj.getClass()) {
                ay5 ay5Var = (ay5) obj;
                if (this.c.equals(ay5Var.c) && this.b.equals(ay5Var.b) && this.d.equals(ay5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + zu2.h(zu2.h(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
