package defpackage;

import j$.util.Objects;
public final class b06 extends xsc {
    public int b;
    public Object c;
    public final xsc d;

    public b06(xsc xscVar) {
        super((byte) 0);
        this.d = xscVar;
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
            f58 f58Var = (f58) this.d.next();
            this.c = f58Var.a;
            i = f58Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
