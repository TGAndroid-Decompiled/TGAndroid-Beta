package defpackage;
public final class s44 {
    public final String a;

    public s44(String str) {
        if (str != null) {
            this.a = str;
        } else {
            w3d.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s44)) {
            return false;
        }
        return this.a.equals(((s44) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return b10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
