package defpackage;
public final class cda {
    public vk9 a;
    public int b;
    public String c;
    public int d;

    public final boolean equals(Object obj) {
        if (obj instanceof cda) {
            cda cdaVar = (cda) obj;
            if (this.b == cdaVar.b && this.a.h == cdaVar.a.h && this.d == cdaVar.d) {
                return true;
            }
            return false;
        }
        return false;
    }
}
