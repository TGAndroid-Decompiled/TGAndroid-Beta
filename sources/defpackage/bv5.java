package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class bv5 extends ujc {
    public final ujc b;
    public Object c;
    public ujc d;

    public bv5(xu5 xu5Var) {
        super((byte) 0);
        ki9 ki9Var = xu5Var.e;
        iv5 iv5Var = ki9Var.a;
        if (iv5Var == null) {
            iv5Var = ki9Var.c();
            ki9Var.a = iv5Var;
        }
        this.b = iv5Var.n();
        this.c = null;
        this.d = z06.e;
    }

    @Override
    public final boolean hasNext() {
        if (!this.d.hasNext() && !this.b.hasNext()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object next() {
        if (!this.d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.b.next();
            this.c = entry.getKey();
            this.d = ((qu5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ru5(obj, this.d.next());
    }
}
