package defpackage;
public final class ft3 implements d79 {
    public static final Object c = new Object();
    public volatile d79 a;
    public volatile Object b;

    public static d79 a(d79 d79Var) {
        if (d79Var instanceof ft3) {
            return d79Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = d79Var;
        return obj;
    }

    @Override
    public final Object mo6get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo6get();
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
