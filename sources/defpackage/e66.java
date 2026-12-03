package defpackage;
public final class e66 implements e29 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile e29 b;

    public e66(e29 e29Var) {
        this.b = e29Var;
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
