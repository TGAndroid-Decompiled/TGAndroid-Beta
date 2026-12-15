package defpackage;
public final class ms3 implements v59 {
    public static final Object c = new Object();
    public volatile v59 a;
    public volatile Object b;

    public static v59 a(v59 v59Var) {
        if (v59Var instanceof ms3) {
            return v59Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = v59Var;
        return obj;
    }

    @Override
    public final Object mo21get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo21get();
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
