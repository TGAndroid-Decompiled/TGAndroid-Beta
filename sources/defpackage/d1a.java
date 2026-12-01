package defpackage;
public final class d1a {
    public k99 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof d1a) {
            d1a d1aVar = (d1a) obj;
            if (this.b == d1aVar.b && this.a.h == d1aVar.a.h && this.d == d1aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
