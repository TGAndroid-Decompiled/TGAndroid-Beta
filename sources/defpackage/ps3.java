package defpackage;
public final class ps3 implements z59 {
    public static final Object c = new Object();
    public volatile z59 a;
    public volatile Object b;

    public static z59 a(z59 z59Var) {
        if (z59Var instanceof ps3) {
            return z59Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = z59Var;
        return obj;
    }

    @Override
    public final Object mo22get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo22get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.a = null;
                }
            }
            return obj;
        }
        return obj2;
    }
}
