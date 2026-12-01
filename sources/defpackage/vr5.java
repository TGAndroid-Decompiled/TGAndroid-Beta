package defpackage;

import j$.util.Objects;
public final class vr5 extends afc {
    public int b;
    public Object c;
    public final afc d;

    public vr5(afc afcVar) {
        super((byte) 0);
        this.d = afcVar;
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
            dv7 dv7Var = (dv7) this.d.next();
            this.c = dv7Var.a;
            i = dv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
