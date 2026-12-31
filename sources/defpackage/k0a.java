package defpackage;
public final class k0a {
    public p99 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof k0a) {
            k0a k0aVar = (k0a) obj;
            if (this.b == k0aVar.b && this.a.h == k0aVar.a.h && this.d == k0aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
