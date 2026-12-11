package defpackage;
public final class i89 {
    public final Class a;
    public final Class b;

    public i89(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static i89 a(Class cls) {
        return new i89(h89.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i89.class == obj.getClass()) {
            i89 i89Var = (i89) obj;
            if (this.b.equals(i89Var.b)) {
                return this.a.equals(i89Var.a);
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
        if (cls2 == h89.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
