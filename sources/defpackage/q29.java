package defpackage;
public final class q29 {
    public final Class a;
    public final Class b;

    public q29(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static q29 a(Class cls) {
        return new q29(p29.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q29.class == obj.getClass()) {
            q29 q29Var = (q29) obj;
            if (this.b.equals(q29Var.b)) {
                return this.a.equals(q29Var.a);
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
        if (cls2 == p29.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
