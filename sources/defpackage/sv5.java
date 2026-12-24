package defpackage;

import j$.util.Objects;
public final class sv5 extends xmc {
    public int b;
    public Object c;
    public final xmc d;

    public sv5(xmc xmcVar) {
        super((byte) 0);
        this.d = xmcVar;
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
            i08 i08Var = (i08) this.d.next();
            this.c = i08Var.a;
            i = i08Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
