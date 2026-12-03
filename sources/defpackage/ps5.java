package defpackage;

import j$.util.Objects;
public final class ps5 extends ufc {
    public int b;
    public Object c;
    public final ufc d;

    public ps5(ufc ufcVar) {
        super((byte) 0);
        this.d = ufcVar;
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
            sv7 sv7Var = (sv7) this.d.next();
            this.c = sv7Var.a;
            i = sv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
