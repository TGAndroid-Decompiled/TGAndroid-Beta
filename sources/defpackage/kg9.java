package defpackage;
public final class kg9 {
    public final Class a;
    public final Class b;

    public kg9(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static kg9 a(Class cls) {
        return new kg9(jg9.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kg9.class == obj.getClass()) {
            kg9 kg9Var = (kg9) obj;
            if (this.b.equals(kg9Var.b)) {
                return this.a.equals(kg9Var.a);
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
        if (cls2 == jg9.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
