package defpackage;
public final class mo2 {
    public final String a;
    public final String b;

    public mo2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mo2) {
            mo2 mo2Var = (mo2) obj;
            if (this.a.equals(mo2Var.a) && this.b.equals(mo2Var.b)) {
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
