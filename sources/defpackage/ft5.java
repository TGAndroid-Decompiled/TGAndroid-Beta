package defpackage;

import j$.util.Objects;
public final class ft5 extends rhc {
    public int b;
    public Object c;
    public final rhc d;

    public ft5(rhc rhcVar) {
        super((byte) 0);
        this.d = rhcVar;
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
            jx7 jx7Var = (jx7) this.d.next();
            this.c = jx7Var.a;
            i = jx7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
