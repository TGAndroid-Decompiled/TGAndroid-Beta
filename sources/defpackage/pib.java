package defpackage;
public final class pib implements nib {
    public final Object a = new Object();
    public volatile nib b;
    public Object c;

    public pib(nib nibVar) {
        this.b = nibVar;
    }

    @Override
    public final Object get() {
        if (this.b != null) {
            synchronized (this.a) {
                if (this.b != null) {
                    Object obj = this.b.get();
                    this.c = obj;
                    this.b = null;
                    return obj;
                }
            }
        }
        return this.c;
    }

    public final String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
