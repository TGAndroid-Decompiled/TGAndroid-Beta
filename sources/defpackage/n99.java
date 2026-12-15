package defpackage;
public final class n99 {
    public final Class a;
    public final Class b;

    public n99(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static n99 a(Class cls) {
        return new n99(m99.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n99.class == obj.getClass()) {
            n99 n99Var = (n99) obj;
            if (this.b.equals(n99Var.b)) {
                return this.a.equals(n99Var.a);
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
        if (cls2 == m99.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
