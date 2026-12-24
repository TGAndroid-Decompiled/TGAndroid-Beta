package defpackage;
public final class ei9 {
    public final Class a;
    public final Class b;

    public ei9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static ei9 a(Class cls) {
        return new ei9(di9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ei9.class == obj.getClass()) {
            ei9 ei9Var = (ei9) obj;
            if (this.b.equals(ei9Var.b)) {
                return this.a.equals(ei9Var.a);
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
        if (cls2 == di9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
