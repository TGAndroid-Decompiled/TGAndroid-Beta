package defpackage;
public final class h1a {
    public o99 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof h1a) {
            h1a h1aVar = (h1a) obj;
            if (this.b == h1aVar.b && this.a.h == h1aVar.a.h && this.d == h1aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
