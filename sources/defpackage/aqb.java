package defpackage;
public final class aqb implements ypb {
    public static final o60 d = new o60((byte) 7);
    public final Object a = new Object();
    public volatile ypb b;
    public Object c;

    public aqb(ypb ypbVar) {
        this.b = ypbVar;
    }

    @Override
    public final Object get() {
        ypb ypbVar = this.b;
        o60 o60Var = d;
        if (ypbVar != o60Var) {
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
