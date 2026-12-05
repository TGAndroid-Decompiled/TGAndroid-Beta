package defpackage;
public final class c79 {
    public final Class a;
    public final Class b;

    public c79(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static c79 a(Class cls) {
        return new c79(b79.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c79.class == obj.getClass()) {
            c79 c79Var = (c79) obj;
            if (this.b.equals(c79Var.b)) {
                return this.a.equals(c79Var.a);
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
        if (cls2 == b79.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
