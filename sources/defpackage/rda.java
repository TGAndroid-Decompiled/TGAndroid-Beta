package defpackage;
public final class rda {
    public pl9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof rda) {
            rda rdaVar = (rda) obj;
            if (this.b == rdaVar.b && this.a.h == rdaVar.a.h && this.d == rdaVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
