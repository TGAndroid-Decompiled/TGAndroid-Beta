package defpackage;
public final class kb9 {
    public final Class a;
    public final Class b;

    public kb9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static kb9 a(Class cls) {
        return new kb9(jb9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kb9.class == obj.getClass()) {
            kb9 kb9Var = (kb9) obj;
            if (this.b.equals(kb9Var.b)) {
                return this.a.equals(kb9Var.a);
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
        if (cls2 == jb9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
