package defpackage;
public final class l56 implements n19 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile n19 b;

    public l56(n19 n19Var) {
        this.b = n19Var;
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
