package defpackage;
public final class k59 {
    public final Class a;
    public final Class b;

    public k59(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static k59 a(Class cls) {
        return new k59(j59.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k59.class == obj.getClass()) {
            k59 k59Var = (k59) obj;
            if (this.b.equals(k59Var.b)) {
                return this.a.equals(k59Var.a);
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
        if (cls2 == j59.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
