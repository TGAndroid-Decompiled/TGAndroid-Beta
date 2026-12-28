package defpackage;
public final class et3 implements l59 {
    public static final Object c = new Object();
    public volatile l59 a;
    public volatile Object b;

    public static l59 a(l59 l59Var) {
        if (l59Var instanceof et3) {
            return l59Var;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = l59Var;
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
