package defpackage;
public final class ra4 {
    public final String a;

    public ra4(String str) {
        if (str != null) {
            this.a = str;
        } else {
            uod.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra4)) {
            return false;
        }
        return this.a.equals(((ra4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return y50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
