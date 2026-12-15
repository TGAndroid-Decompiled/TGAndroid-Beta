package defpackage;
public final class p99 {
    public final Class a;
    public final Class b;

    public p99(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static p99 a(Class cls) {
        return new p99(o99.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p99.class == obj.getClass()) {
            p99 p99Var = (p99) obj;
            if (this.b.equals(p99Var.b)) {
                return this.a.equals(p99Var.a);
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
        if (cls2 == o99.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
