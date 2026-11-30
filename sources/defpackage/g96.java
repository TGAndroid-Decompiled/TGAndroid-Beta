package defpackage;
public final class g96 {
    public final Object a;
    public o31 b = new o31();
    public boolean c;
    public boolean d;

    public g96(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g96.class == obj.getClass()) {
            return this.a.equals(((g96) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
