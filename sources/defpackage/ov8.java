package defpackage;
public final class ov8 {
    public final String a;
    public final String b;
    public final int c;

    public ov8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ov8) {
            ov8 ov8Var = (ov8) obj;
            if (this.a.equals(ov8Var.a) && this.b.equals(ov8Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }
}
