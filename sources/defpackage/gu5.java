package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class gu5 extends bic {
    public final bic b;
    public Object c;
    public bic d;

    public gu5(cu5 cu5Var) {
        super((byte) 0);
        ih9 ih9Var = cu5Var.e;
        nu5 nu5Var = ih9Var.a;
        if (nu5Var == null) {
            nu5Var = ih9Var.c();
            ih9Var.a = nu5Var;
        }
        this.b = nu5Var.n();
        this.c = null;
        this.d = d06.e;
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
            this.d = ((vt5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new wt5(obj, this.d.next());
    }
}
