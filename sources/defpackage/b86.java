package defpackage;
public final class b86 implements g59 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile g59 b;

    public b86(g59 g59Var) {
        this.b = g59Var;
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
