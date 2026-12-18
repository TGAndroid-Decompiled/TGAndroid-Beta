package defpackage;
public final class uxb implements sxb {
    public static final f60 d = new f60((byte) 7);
    public final Object a = new Object();
    public volatile sxb b;
    public Object c;

    public uxb(sxb sxbVar) {
        this.b = sxbVar;
    }

    @Override
    public final Object get() {
        sxb sxbVar = this.b;
        f60 f60Var = d;
        if (sxbVar != f60Var) {
            synchronized (this.a) {
                if (this.b != f60Var) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = f60Var;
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
