package defpackage;
public final class pa4 {
    public final String a;

    public pa4(String str) {
        if (str != null) {
            this.a = str;
        } else {
            pod.j("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa4)) {
            return false;
        }
        return this.a.equals(((pa4) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return y50.k(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
