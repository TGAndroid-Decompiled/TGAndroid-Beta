package defpackage;
public final class q54 {
    public final String a;

    public q54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            g7d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q54)) {
            return false;
        }
        return this.a.equals(((q54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return z00.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
