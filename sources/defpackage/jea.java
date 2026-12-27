package defpackage;
public final class jea {
    public jm9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof jea) {
            jea jeaVar = (jea) obj;
            if (this.b == jeaVar.b && this.a.h == jeaVar.a.h && this.d == jeaVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
