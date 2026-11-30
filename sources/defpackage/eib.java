package defpackage;
public final class eib implements cib {
    public static final l40 d = new l40((byte) 7);
    public final Object a = new Object();
    public volatile cib b;
    public Object c;

    public eib(cib cibVar) {
        this.b = cibVar;
    }

    @Override
    public final Object get() {
        cib cibVar = this.b;
        l40 l40Var = d;
        if (cibVar != l40Var) {
            synchronized (this.a) {
                if (this.b != l40Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = l40Var;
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
