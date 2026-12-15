package defpackage;
public final class i5a {
    public xd9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof i5a) {
            i5a i5aVar = (i5a) obj;
            if (this.b == i5aVar.b && this.a.h == i5aVar.a.h && this.d == i5aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
