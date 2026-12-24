package defpackage;
public final class h7a {
    public vf9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof h7a) {
            h7a h7aVar = (h7a) obj;
            if (this.b == h7aVar.b && this.a.h == h7aVar.a.h && this.d == h7aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
