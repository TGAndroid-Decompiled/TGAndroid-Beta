package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class os5 extends vfc {
    public final vfc b;
    public Object c;
    public vfc d;

    public os5(ks5 ks5Var) {
        super((byte) 0);
        ye9 ye9Var = ks5Var.e;
        vs5 vs5Var = ye9Var.a;
        if (vs5Var == null) {
            vs5Var = ye9Var.c();
            ye9Var.a = vs5Var;
        }
        this.b = vs5Var.n();
        this.c = null;
        this.d = ly5.e;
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
            this.d = ((ds5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new es5(obj, this.d.next());
    }
}
