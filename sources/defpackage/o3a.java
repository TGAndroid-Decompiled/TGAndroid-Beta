package defpackage;
public final class o3a {
    public wb9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof o3a) {
            o3a o3aVar = (o3a) obj;
            if (this.b == o3aVar.b && this.a.h == o3aVar.a.h && this.d == o3aVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
