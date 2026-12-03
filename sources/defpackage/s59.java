package defpackage;
public final class s59 {
    public final Class a;
    public final Class b;

    public s59(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static s59 a(Class cls) {
        return new s59(r59.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s59.class == obj.getClass()) {
            s59 s59Var = (s59) obj;
            if (this.b.equals(s59Var.b)) {
                return this.a.equals(s59Var.a);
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
        if (cls2 == r59.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
