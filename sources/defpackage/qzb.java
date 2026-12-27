package defpackage;
public final class qzb implements ozb {
    public static final d70 d = new d70((byte) 7);
    public final Object a = new Object();
    public volatile ozb b;
    public Object c;

    public qzb(ozb ozbVar) {
        this.b = ozbVar;
    }

    @Override
    public final Object get() {
        ozb ozbVar = this.b;
        d70 d70Var = d;
        if (ozbVar != d70Var) {
            synchronized (this.a) {
                if (this.b != d70Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = d70Var;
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
