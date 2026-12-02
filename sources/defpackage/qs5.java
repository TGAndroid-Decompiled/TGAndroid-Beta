package defpackage;

import j$.util.Objects;
public final class qs5 extends vfc {
    public int b;
    public Object c;
    public final vfc d;

    public qs5(vfc vfcVar) {
        super((byte) 0);
        this.d = vfcVar;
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
            tv7 tv7Var = (tv7) this.d.next();
            this.c = tv7Var.a;
            i = tv7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
