package defpackage;
public final class l5a {
    public ae9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof l5a) {
            l5a l5aVar = (l5a) obj;
            if (this.b == l5aVar.b && this.a.h == l5aVar.a.h && this.d == l5aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
