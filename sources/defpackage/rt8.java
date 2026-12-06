package defpackage;
public final class rt8 {
    public final String a;
    public final String b;
    public final int c;

    public rt8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rt8) {
            rt8 rt8Var = (rt8) obj;
            if (this.a.equals(rt8Var.a) && this.b.equals(rt8Var.b)) {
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
