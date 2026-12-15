package defpackage;
public final class ipb implements gpb {
    public static final u50 d = new u50((byte) 7);
    public final Object a = new Object();
    public volatile gpb b;
    public Object c;

    public ipb(gpb gpbVar) {
        this.b = gpbVar;
    }

    @Override
    public final Object get() {
        gpb gpbVar = this.b;
        u50 u50Var = d;
        if (gpbVar != u50Var) {
            synchronized (this.a) {
                if (this.b != u50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = u50Var;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
