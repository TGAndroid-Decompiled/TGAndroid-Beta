package defpackage;

import j$.util.Objects;
public final class a16 extends jee {
    public int b;
    public Object c;
    public final jee d;

    public a16(jee jeeVar) {
        super((byte) 0);
        this.d = jeeVar;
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
            p68 p68Var = (p68) this.d.next();
            this.c = p68Var.a;
            i = p68Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
