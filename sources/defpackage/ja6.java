package defpackage;
public final class ja6 {
    public final Object a;
    public o31 b = new o31();
    public boolean c;
    public boolean d;

    public ja6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ja6.class == obj.getClass()) {
            return this.a.equals(((ja6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
