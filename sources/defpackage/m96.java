package defpackage;
public final class m96 implements x79 {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile x79 b;

    public m96(x79 x79Var) {
        this.b = x79Var;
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
