package defpackage;
public final class rd6 {
    public final Object a;
    public final String b;

    public rd6(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rd6) {
                rd6 rd6Var = (rd6) obj;
                if (this.a == rd6Var.a && this.b.equals(rd6Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (System.identityHashCode(this.a) * 31);
    }
}
