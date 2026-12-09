package defpackage;
public final class oa0 extends a23 {
    public final String a;

    public oa0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a23) {
            return this.a.equals(((oa0) ((a23) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return k10.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
