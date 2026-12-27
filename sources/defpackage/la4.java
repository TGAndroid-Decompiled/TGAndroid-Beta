package defpackage;
public final class la4 {
    public final String a;

    public la4(String str) {
        if (str != null) {
            this.a = str;
        } else {
            yaf.i("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof la4)) {
            return false;
        }
        return this.a.equals(((la4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return w50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
