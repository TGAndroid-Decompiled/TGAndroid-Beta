package defpackage;
public final class cf6 {
    public final Object a;
    public f51 b = new f51();
    public boolean c;
    public boolean d;

    public cf6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cf6.class == obj.getClass()) {
            return this.a.equals(((cf6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
