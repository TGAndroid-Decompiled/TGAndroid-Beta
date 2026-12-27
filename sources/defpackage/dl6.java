package defpackage;
public final class dl6 {
    public final Object a;
    public h61 b = new h61();
    public boolean c;
    public boolean d;

    public dl6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dl6.class == obj.getClass()) {
            return this.a.equals(((dl6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
