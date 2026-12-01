package defpackage;
public final class hl2 {
    public final String a;
    public final String b;

    public hl2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hl2) {
            hl2 hl2Var = (hl2) obj;
            if (this.a.equals(hl2Var.a) && this.b.equals(hl2Var.b)) {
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
