package defpackage;
public final class rc6 {
    public final Object a;
    public r41 b = new r41();
    public boolean c;
    public boolean d;

    public rc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rc6.class == obj.getClass()) {
            return this.a.equals(((rc6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
