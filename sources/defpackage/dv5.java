package defpackage;

import j$.util.Objects;
public final class dv5 extends ujc {
    public int b;
    public Object c;
    public final ujc d;

    public dv5(ujc ujcVar) {
        super((byte) 0);
        this.d = ujcVar;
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
            yy7 yy7Var = (yy7) this.d.next();
            this.c = yy7Var.a;
            i = yy7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
