package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class dt5 extends rhc {
    public final rhc b;
    public Object c;
    public rhc d;

    public dt5(zs5 zs5Var) {
        super((byte) 0);
        ng9 ng9Var = zs5Var.e;
        kt5 kt5Var = ng9Var.a;
        if (kt5Var == null) {
            kt5Var = ng9Var.c();
            ng9Var.a = kt5Var;
        }
        this.b = kt5Var.n();
        this.c = null;
        this.d = bz5.e;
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
            this.d = ((ss5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new ts5(obj, this.d.next());
    }
}
