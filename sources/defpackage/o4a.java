package defpackage;
public final class o4a {
    public id9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof o4a) {
            o4a o4aVar = (o4a) obj;
            if (this.b == o4aVar.b && this.a.h == o4aVar.a.h && this.d == o4aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
