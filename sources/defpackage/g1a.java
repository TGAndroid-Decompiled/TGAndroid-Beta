package defpackage;
public final class g1a {
    public m99 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof g1a) {
            g1a g1aVar = (g1a) obj;
            if (this.b == g1aVar.b && this.a.h == g1aVar.a.h && this.d == g1aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
