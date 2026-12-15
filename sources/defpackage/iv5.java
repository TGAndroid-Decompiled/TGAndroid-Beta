package defpackage;

import j$.util.Objects;
public final class iv5 extends fkc {
    public int b;
    public Object c;
    public final fkc d;

    public iv5(fkc fkcVar) {
        super((byte) 0);
        this.d = fkcVar;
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
            ez7 ez7Var = (ez7) this.d.next();
            this.c = ez7Var.a;
            i = ez7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
