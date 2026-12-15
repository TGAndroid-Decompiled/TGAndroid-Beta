package defpackage;

import j$.util.Objects;
public final class fv5 extends bkc {
    public int b;
    public Object c;
    public final bkc d;

    public fv5(bkc bkcVar) {
        super((byte) 0);
        this.d = bkcVar;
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
            bz7 bz7Var = (bz7) this.d.next();
            this.c = bz7Var.a;
            i = bz7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
