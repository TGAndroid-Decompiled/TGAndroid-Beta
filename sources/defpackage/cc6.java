package defpackage;
public final class cc6 {
    public final Object a;
    public m41 b = new m41();
    public boolean c;
    public boolean d;

    public cc6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cc6.class == obj.getClass()) {
            return this.a.equals(((cc6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
