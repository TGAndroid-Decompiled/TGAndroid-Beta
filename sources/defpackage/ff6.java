package defpackage;
public final class ff6 implements ke9 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile ke9 b;

    public ff6(ke9 ke9Var) {
        this.b = ke9Var;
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
