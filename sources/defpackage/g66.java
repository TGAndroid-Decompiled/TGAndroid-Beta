package defpackage;
public final class g66 implements f29 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile f29 b;

    public g66(f29 f29Var) {
        this.b = f29Var;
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
