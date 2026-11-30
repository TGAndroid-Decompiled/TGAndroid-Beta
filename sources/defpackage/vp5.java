package defpackage;

import j$.util.Objects;
public final class vp5 extends mcc {
    public int b;
    public Object c;
    public final mcc d;

    public vp5(mcc mccVar) {
        super((byte) 0);
        this.d = mccVar;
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
            qs7 qs7Var = (qs7) this.d.next();
            this.c = qs7Var.a;
            i = qs7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
