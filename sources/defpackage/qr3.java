package defpackage;
public final class qr3 implements c29 {
    public static final Object c = new Object();
    public volatile c29 a;
    public volatile Object b;

    public static c29 a(c29 c29Var) {
        if (c29Var instanceof qr3) {
            return c29Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = c29Var;
        return obj;
    }

    @Override
    public final Object mo11get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.mo11get();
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
