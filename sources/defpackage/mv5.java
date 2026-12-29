package defpackage;

import j$.util.Objects;
public final class mv5 extends s8f {
    public int b;
    public Object c;
    public final s8f d;

    public mv5(s8f s8fVar) {
        super((byte) 0);
        this.d = s8fVar;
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
            o08 o08Var = (o08) this.d.next();
            this.c = o08Var.a;
            i = o08Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
