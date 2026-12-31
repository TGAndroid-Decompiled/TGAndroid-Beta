package defpackage;
public final class ds8 {
    public final String a;
    public final String b;
    public final int c;

    public ds8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ds8) {
            ds8 ds8Var = (ds8) obj;
            if (this.a.equals(ds8Var.a) && this.b.equals(ds8Var.b)) {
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
