package defpackage;
public final class kf6 implements od9 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile od9 b;

    public kf6(od9 od9Var) {
        this.b = od9Var;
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
