package defpackage;
public final class uv8 {
    public final String a;
    public final String b;
    public final int c;

    public uv8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uv8) {
            uv8 uv8Var = (uv8) obj;
            if (this.a.equals(uv8Var.a) && this.b.equals(uv8Var.b)) {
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
