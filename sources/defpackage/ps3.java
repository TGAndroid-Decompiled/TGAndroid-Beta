package defpackage;
public final class ps3 implements b69 {
    public static final Object c = new Object();
    public volatile b69 a;
    public volatile Object b;

    public static b69 a(b69 b69Var) {
        if (b69Var instanceof ps3) {
            return b69Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = b69Var;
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
