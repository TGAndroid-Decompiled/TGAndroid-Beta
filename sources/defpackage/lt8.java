package defpackage;
public final class lt8 {
    public final String a;
    public final String b;
    public final int c;

    public lt8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lt8) {
            lt8 lt8Var = (lt8) obj;
            if (this.a.equals(lt8Var.a) && this.b.equals(lt8Var.b)) {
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
