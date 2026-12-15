package defpackage;
public final class f5a {
    public ud9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof f5a) {
            f5a f5aVar = (f5a) obj;
            if (this.b == f5aVar.b && this.a.h == f5aVar.a.h && this.d == f5aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
