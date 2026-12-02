package defpackage;
public final class da0 extends q13 {
    public final String a;

    public da0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q13) {
            return this.a.equals(((da0) ((q13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return z00.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
