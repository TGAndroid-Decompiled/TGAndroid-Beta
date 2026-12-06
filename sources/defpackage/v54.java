package defpackage;
public final class v54 {
    public final String a;

    public v54(String str) {
        if (str != null) {
            this.a = str;
        } else {
            i8d.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v54)) {
            return false;
        }
        return this.a.equals(((v54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return f10.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
