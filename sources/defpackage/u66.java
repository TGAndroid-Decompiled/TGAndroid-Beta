package defpackage;
public final class u66 implements v39 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile v39 b;

    public u66(v39 v39Var) {
        this.b = v39Var;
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
