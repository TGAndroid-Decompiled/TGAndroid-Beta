package defpackage;
public final class v64 {
    public final String a;

    public v64(String str) {
        if (str != null) {
            this.a = str;
        } else {
            i1g.h("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v64)) {
            return false;
        }
        return this.a.equals(((v64) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return h50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
