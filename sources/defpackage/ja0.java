package defpackage;
public final class ja0 extends v13 {
    public final String a;

    public ja0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v13) {
            return this.a.equals(((ja0) ((v13) obj)).a);
        }
        return false;
    }

    public final int hashCode() {
        return 1000003 ^ this.a.hashCode();
    }

    public final String toString() {
        return f10.k(new StringBuilder("Log{content="), this.a, "}");
    }
}
