package defpackage;
public final class a4a {
    public sc9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof a4a) {
            a4a a4aVar = (a4a) obj;
            if (this.b == a4aVar.b && this.a.h == a4aVar.a.h && this.d == a4aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
