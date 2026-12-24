package defpackage;
public final class ts3 implements w79 {
    public static final Object c = new Object();
    public volatile w79 a;
    public volatile Object b;

    public static w79 a(w79 w79Var) {
        if (w79Var instanceof ts3) {
            return w79Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = w79Var;
        return obj;
    }

    @Override
    public final Object mo8get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo8get();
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
