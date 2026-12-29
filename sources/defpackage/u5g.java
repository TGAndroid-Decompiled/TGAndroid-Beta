package defpackage;
public final class u5g implements y5g {
    public static final Object c = new Object();
    public volatile v5g a;
    public volatile Object b;

    public static u5g b(v5g v5gVar) {
        if (v5gVar instanceof u5g) {
            return (u5g) v5gVar;
        }
        ?? obj = new Object();
        obj.b = c;
        obj.a = v5gVar;
        return obj;
    }

    @Override
    public final Object a() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.a();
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
