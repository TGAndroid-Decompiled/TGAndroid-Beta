package defpackage;
public final class n64 {
    public final String a;

    public n64(String str) {
        if (str != null) {
            this.a = str;
        } else {
            xad.f("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n64)) {
            return false;
        }
        return this.a.equals(((n64) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return o40.l(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
