package defpackage;
public final class h96 implements f79 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile f79 b;

    public h96(f79 f79Var) {
        this.b = f79Var;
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
