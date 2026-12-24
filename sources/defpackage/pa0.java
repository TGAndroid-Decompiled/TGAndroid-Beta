package defpackage;
public final class pa0 extends i23 {
    public final String a;

    public pa0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i23) {
            return this.a.equals(((pa0) ((i23) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return o40.l(new StringBuilder("Log{content="), this.a, "}");
    }
}
