package defpackage;
public final class gt3 implements e79 {
    public static final Object c = new Object();
    public volatile e79 a;
    public volatile Object b;

    public static e79 a(e79 e79Var) {
        if (e79Var instanceof gt3) {
            return e79Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = e79Var;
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
