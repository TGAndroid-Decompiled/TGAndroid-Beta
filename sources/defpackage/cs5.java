package defpackage;

import j$.util.Objects;
public final class cs5 extends vgf {
    public int b;
    public Object c;
    public final vgf d;

    public cs5(vgf vgfVar) {
        super((byte) 0);
        this.d = vgfVar;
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
            hw7 hw7Var = (hw7) this.d.next();
            this.c = hw7Var.a;
            i = hw7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
