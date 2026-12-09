package defpackage;
public final class r89 {
    public final Class a;
    public final Class b;

    public r89(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static r89 a(Class cls) {
        return new r89(q89.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r89.class == obj.getClass()) {
            r89 r89Var = (r89) obj;
            if (this.b.equals(r89Var.b)) {
                return this.a.equals(r89Var.a);
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == q89.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
