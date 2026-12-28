package defpackage;
public final class snb implements qnb {
    public static final o60 d = new o60((byte) 7);
    public final Object a = new Object();
    public volatile qnb b;
    public Object c;

    public snb(qnb qnbVar) {
        this.b = qnbVar;
    }

    @Override
    public final Object get() {
        qnb qnbVar = this.b;
        o60 o60Var = d;
        if (qnbVar != o60Var) {
            synchronized (this.a) {
                if (this.b != o60Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = o60Var;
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
