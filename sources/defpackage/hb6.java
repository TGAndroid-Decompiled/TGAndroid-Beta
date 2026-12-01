package defpackage;
public final class hb6 {
    public final Object a;
    public z31 b = new z31();
    public boolean c;
    public boolean d;

    public hb6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hb6.class == obj.getClass()) {
            return this.a.equals(((hb6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
