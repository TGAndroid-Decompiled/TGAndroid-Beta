package defpackage;
public final class nf6 implements ne9 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile ne9 b;

    public nf6(ne9 ne9Var) {
        this.b = ne9Var;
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
