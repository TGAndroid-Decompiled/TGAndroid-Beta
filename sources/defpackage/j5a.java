package defpackage;
public final class j5a {
    public yd9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof j5a) {
            j5a j5aVar = (j5a) obj;
            if (this.b == j5aVar.b && this.a.h == j5aVar.a.h && this.d == j5aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
