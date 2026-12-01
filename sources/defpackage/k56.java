package defpackage;
public final class k56 implements o19 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile o19 b;

    public k56(o19 o19Var) {
        this.b = o19Var;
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
