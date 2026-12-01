package defpackage;
public final class k56 implements k19 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile k19 b;

    public k56(k19 k19Var) {
        this.b = k19Var;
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
