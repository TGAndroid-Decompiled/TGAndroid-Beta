package defpackage;

import j$.util.Objects;
public final class vr5 extends vec {
    public int b;
    public Object c;
    public final vec d;

    public vr5(vec vecVar) {
        super((byte) 0);
        this.d = vecVar;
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
            zu7 zu7Var = (zu7) this.d.next();
            this.c = zu7Var.a;
            i = zu7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
