package defpackage;
public final class aq3 implements az8 {
    public static final Object c = new Object();
    public volatile az8 a;
    public volatile Object b;

    public static az8 a(az8 az8Var) {
        if (az8Var instanceof aq3) {
            return az8Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = az8Var;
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
