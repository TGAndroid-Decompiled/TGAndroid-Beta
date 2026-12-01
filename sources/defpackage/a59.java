package defpackage;
public final class a59 {
    public final Class a;
    public final Class b;

    public a59(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static a59 a(Class cls) {
        return new a59(z49.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a59.class == obj.getClass()) {
            a59 a59Var = (a59) obj;
            if (this.b.equals(a59Var.b)) {
                return this.a.equals(a59Var.a);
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
        if (cls2 == z49.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
