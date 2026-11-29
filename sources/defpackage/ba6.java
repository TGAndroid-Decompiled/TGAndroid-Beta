package defpackage;
public final class ba6 {
    public final Object a;
    public n41 b = new n41();
    public boolean c;
    public boolean d;

    public ba6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ba6.class == obj.getClass()) {
            return this.a.equals(((ba6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
