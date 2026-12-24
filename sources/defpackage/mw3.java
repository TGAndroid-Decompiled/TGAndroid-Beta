package defpackage;
public final class mw3 implements le9 {
    public static final Object c = new Object();
    public volatile le9 a;
    public volatile Object b;

    public static le9 a(le9 le9Var) {
        if (le9Var instanceof mw3) {
            return le9Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = le9Var;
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
