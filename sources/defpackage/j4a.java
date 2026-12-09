package defpackage;
public final class j4a {
    public bd9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof j4a) {
            j4a j4aVar = (j4a) obj;
            if (this.b == j4aVar.b && this.a.h == j4aVar.a.h && this.d == j4aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
