package defpackage;
public final class k36 implements bz8 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile bz8 b;

    public k36(bz8 bz8Var) {
        this.b = bz8Var;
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
