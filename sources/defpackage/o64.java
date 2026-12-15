package defpackage;
public final class o64 {
    public final String a;

    public o64(String str) {
        if (str != null) {
            this.a = str;
        } else {
            bbd.f("name is null");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o64)) {
            return false;
        }
        return this.a.equals(((o64) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return o40.l(new StringBuilder("Encoding{name=\""), this.a, "\"}");
    }
}
