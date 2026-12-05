package defpackage;
public final class d3a {
    public nb9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof d3a) {
            d3a d3aVar = (d3a) obj;
            if (this.b == d3aVar.b && this.a.h == d3aVar.a.h && this.d == d3aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
