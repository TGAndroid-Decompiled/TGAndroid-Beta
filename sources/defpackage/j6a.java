package defpackage;
public final class j6a {
    public af9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof j6a) {
            j6a j6aVar = (j6a) obj;
            if (this.b == j6aVar.b && this.a.h == j6aVar.a.h && this.d == j6aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
