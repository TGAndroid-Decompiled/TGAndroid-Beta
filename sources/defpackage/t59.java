package defpackage;
public final class t59 {
    public final Class a;
    public final Class b;

    public t59(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static t59 a(Class cls) {
        return new t59(s59.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t59.class == obj.getClass()) {
            t59 t59Var = (t59) obj;
            if (this.b.equals(t59Var.b)) {
                return this.a.equals(t59Var.a);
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
        if (cls2 == s59.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
