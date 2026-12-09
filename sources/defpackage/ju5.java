package defpackage;

import j$.util.Objects;
public final class ju5 extends lic {
    public int b;
    public Object c;
    public final lic d;

    public ju5(lic licVar) {
        super((byte) 0);
        this.d = licVar;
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
            oy7 oy7Var = (oy7) this.d.next();
            this.c = oy7Var.a;
            i = oy7Var.a();
            this.b = i;
        }
        this.b = i - 1;
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return obj;
    }
}
