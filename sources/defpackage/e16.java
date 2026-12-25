package defpackage;

import j$.util.Objects;
public final class e16 extends wtc {
    public int b;
    public Object c;
    public final wtc d;

    public e16(wtc wtcVar) {
        super((byte) 0);
        this.d = wtcVar;
    }

    @Override
    public final boolean hasNext() {
        if (this.b <= 0 && !this.d.hasNext()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object next() {
        int i = this.b;
        if (i <= 0) {
            g68 g68Var = (g68) this.d.next();
            this.c = g68Var.a;
            i = g68Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
