package defpackage;

import j$.util.Objects;
public final class iu5 extends bic {
    public int b;
    public Object c;
    public final bic d;

    public iu5(bic bicVar) {
        super((byte) 0);
        this.d = bicVar;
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
            by7 by7Var = (by7) this.d.next();
            this.c = by7Var.a;
            i = by7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
