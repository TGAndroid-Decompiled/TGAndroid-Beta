package defpackage;
public final class ee6 implements vc9 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile vc9 b;

    public ee6(vc9 vc9Var) {
        this.b = vc9Var;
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
