package defpackage;
public final class rea {
    public pm9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof rea) {
            rea reaVar = (rea) obj;
            if (this.b == reaVar.b && this.a.h == reaVar.a.h && this.d == reaVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
