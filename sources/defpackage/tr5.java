package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class tr5 extends afc {
    public final afc b;
    public Object c;
    public afc d;

    public tr5(pr5 pr5Var) {
        super((byte) 0);
        ie9 ie9Var = pr5Var.e;
        as5 as5Var = ie9Var.a;
        if (as5Var == null) {
            as5Var = ie9Var.c();
            ie9Var.a = as5Var;
        }
        this.b = as5Var.n();
        this.c = null;
        this.d = qx5.e;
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
            this.d = ((ir5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new jr5(obj, this.d.next());
    }
}
