package defpackage;
public final class v39 {
    public final String a;
    public final String b;
    public final int c;

    public v39(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v39) {
            v39 v39Var = (v39) obj;
            if (this.a.equals(v39Var.a) && this.b.equals(v39Var.b)) {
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
