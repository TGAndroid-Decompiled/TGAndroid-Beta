package defpackage;
public final class oa0 extends y13 {
    public final String a;

    public oa0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y13) {
            return this.a.equals(((oa0) ((y13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return j10.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
