package defpackage;
public final class qs3 implements c69 {
    public static final Object c = new Object();
    public volatile c69 a;
    public volatile Object b;

    public static c69 a(c69 c69Var) {
        if (c69Var instanceof qs3) {
            return c69Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = c69Var;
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
