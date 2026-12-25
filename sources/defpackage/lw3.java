package defpackage;
public final class lw3 implements nd9 {
    public static final Object c = new Object();
    public volatile nd9 a;
    public volatile Object b;

    public static nd9 a(nd9 nd9Var) {
        if (nd9Var instanceof lw3) {
            return nd9Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = nd9Var;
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
