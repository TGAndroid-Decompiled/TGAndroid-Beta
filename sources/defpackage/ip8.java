package defpackage;
public final class ip8 {
    public final String a;
    public final String b;
    public final int c;

    public ip8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ip8) {
            ip8 ip8Var = (ip8) obj;
            if (this.a.equals(ip8Var.a) && this.b.equals(ip8Var.b)) {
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
