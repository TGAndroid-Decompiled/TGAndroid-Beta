package defpackage;
public final class ss3 implements v79 {
    public static final Object c = new Object();
    public volatile v79 a;
    public volatile Object b;

    public static v79 a(v79 v79Var) {
        if (v79Var instanceof ss3) {
            return v79Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = v79Var;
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
