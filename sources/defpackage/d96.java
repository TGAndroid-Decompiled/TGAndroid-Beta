package defpackage;
public final class d96 implements n59 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile n59 b;

    public d96(n59 n59Var) {
        this.b = n59Var;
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
