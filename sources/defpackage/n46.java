package defpackage;
public final class n46 implements k09 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile k09 b;

    public n46(k09 k09Var) {
        this.b = k09Var;
    }

    @Override
    public final Object get() {
        Object obj;
        Object obj2 = this.a;
        Object obj3 = c;
        if (obj2 == obj3) {
            synchronized (this) {
                obj = this.a;
                if (obj == obj3) {
                    obj = this.b.get();
                    this.a = obj;
                    this.b = null;
                }
            }
            return obj;
        }
        return obj2;
    }
}
