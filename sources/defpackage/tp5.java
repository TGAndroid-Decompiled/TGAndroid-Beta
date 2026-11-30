package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class tp5 extends mcc {
    public final mcc b;
    public Object c;
    public mcc d;

    public tp5(pp5 pp5Var) {
        super((byte) 0);
        wb9 wb9Var = pp5Var.e;
        aq5 aq5Var = wb9Var.a;
        if (aq5Var == null) {
            aq5Var = wb9Var.c();
            wb9Var.a = aq5Var;
        }
        this.b = aq5Var.n();
        this.c = null;
        this.d = pv5.e;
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
            this.d = ((ip5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new jp5(obj, this.d.next());
    }
}
