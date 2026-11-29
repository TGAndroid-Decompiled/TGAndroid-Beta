package defpackage;

import j$.util.Objects;
public final class rq5 extends xcc {
    public int b;
    public Object c;
    public final xcc d;

    public rq5(xcc xccVar) {
        super((byte) 0);
        this.d = xccVar;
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
            at7 at7Var = (at7) this.d.next();
            this.c = at7Var.a;
            i = at7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
