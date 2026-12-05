package defpackage;
public final class p66 implements m39 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile m39 b;

    public p66(m39 m39Var) {
        this.b = m39Var;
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
