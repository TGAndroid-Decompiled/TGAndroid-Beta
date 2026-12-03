package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class ps5 extends vfc {
    public final vfc b;
    public Object c;
    public vfc d;

    public ps5(ls5 ls5Var) {
        super((byte) 0);
        ye9 ye9Var = ls5Var.e;
        ws5 ws5Var = ye9Var.a;
        if (ws5Var == null) {
            ws5Var = ye9Var.c();
            ye9Var.a = ws5Var;
        }
        this.b = ws5Var.n();
        this.c = null;
        this.d = my5.e;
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
            this.d = ((es5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new fs5(obj, this.d.next());
    }
}
