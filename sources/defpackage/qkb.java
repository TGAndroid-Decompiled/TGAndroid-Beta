package defpackage;
public final class qkb implements okb {
    public static final v40 d = new v40((byte) 7);
    public final Object a = new Object();
    public volatile okb b;
    public Object c;

    public qkb(okb okbVar) {
        this.b = okbVar;
    }

    @Override
    public final Object get() {
        okb okbVar = this.b;
        v40 v40Var = d;
        if (okbVar != v40Var) {
            synchronized (this.a) {
                if (this.b != v40Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = v40Var;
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
