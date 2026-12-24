package defpackage;
public final class nw3 implements me9 {
    public static final Object c = new Object();
    public volatile me9 a;
    public volatile Object b;

    public static me9 a(me9 me9Var) {
        if (me9Var instanceof nw3) {
            return me9Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = me9Var;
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
