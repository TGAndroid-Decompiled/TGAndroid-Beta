package defpackage;

import j$.util.Objects;
public final class i16 extends fvc {
    public int b;
    public Object c;
    public final fvc d;

    public i16(fvc fvcVar) {
        super((byte) 0);
        this.d = fvcVar;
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
            u68 u68Var = (u68) this.d.next();
            this.c = u68Var.a;
            i = u68Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
