package defpackage;
public final class fnb implements dnb {
    public static final o50 d = new o50((byte) 7);
    public final Object a = new Object();
    public volatile dnb b;
    public Object c;

    public fnb(dnb dnbVar) {
        this.b = dnbVar;
    }

    @Override
    public final Object get() {
        dnb dnbVar = this.b;
        o50 o50Var = d;
        if (dnbVar != o50Var) {
            synchronized (this.a) {
                if (this.b != o50Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = o50Var;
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
