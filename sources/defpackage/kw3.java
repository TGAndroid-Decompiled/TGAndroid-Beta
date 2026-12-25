package defpackage;
public final class kw3 implements md9 {
    public static final Object c = new Object();
    public volatile md9 a;
    public volatile Object b;

    public static md9 a(md9 md9Var) {
        if (md9Var instanceof kw3) {
            return md9Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = md9Var;
        return obj;
    }

    @Override
    public final Object mo24get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo24get();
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
