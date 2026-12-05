package defpackage;
public final class r54 {
    public final String a;

    public r54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            b8d.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r54)) {
            return false;
        }
        return this.a.equals(((r54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return a10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
