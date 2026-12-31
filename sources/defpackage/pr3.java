package defpackage;
public final class pr3 implements v19 {
    public static final Object c = new Object();
    public volatile v19 a;
    public volatile Object b;

    public static v19 a(v19 v19Var) {
        if (v19Var instanceof pr3) {
            return v19Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = v19Var;
        return obj;
    }

    @Override
    public final Object mo4get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo4get();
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
