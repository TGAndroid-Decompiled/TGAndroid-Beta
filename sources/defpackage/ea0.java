package defpackage;
public final class ea0 extends q13 {
    public final String a;

    public ea0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q13) {
            return this.a.equals(((ea0) ((q13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return a10.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
