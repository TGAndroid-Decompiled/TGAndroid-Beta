package defpackage;
public final class uo2 {
    public final String a;
    public final String b;

    public uo2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uo2) {
            uo2 uo2Var = (uo2) obj;
            if (this.a.equals(uo2Var.a) && this.b.equals(uo2Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
