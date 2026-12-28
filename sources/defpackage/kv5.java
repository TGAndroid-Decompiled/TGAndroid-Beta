package defpackage;

import j$.util.Objects;
public final class kv5 extends b5f {
    public int b;
    public Object c;
    public final b5f d;

    public kv5(b5f b5fVar) {
        super((byte) 0);
        this.d = b5fVar;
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
            iz7 iz7Var = (iz7) this.d.next();
            this.c = iz7Var.a;
            i = iz7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
