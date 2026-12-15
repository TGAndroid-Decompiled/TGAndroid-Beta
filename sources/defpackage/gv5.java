package defpackage;

import j$.util.Objects;
public final class gv5 extends dkc {
    public int b;
    public Object c;
    public final dkc d;

    public gv5(dkc dkcVar) {
        super((byte) 0);
        this.d = dkcVar;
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
            cz7 cz7Var = (cz7) this.d.next();
            this.c = cz7Var.a;
            i = cz7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
