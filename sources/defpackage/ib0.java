package defpackage;
public final class ib0 extends q13 {
    public final String a;

    public ib0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q13) {
            return this.a.equals(((ib0) ((q13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return h50.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
