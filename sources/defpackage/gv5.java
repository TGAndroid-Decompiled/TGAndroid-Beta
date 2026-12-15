package defpackage;

import j$.util.Objects;
import java.util.Map;
public final class gv5 extends fkc {
    public final fkc b;
    public Object c;
    public fkc d;

    public gv5(cv5 cv5Var) {
        super((byte) 0);
        qi9 qi9Var = cv5Var.e;
        nv5 nv5Var = qi9Var.a;
        if (nv5Var == null) {
            nv5Var = qi9Var.c();
            qi9Var.a = nv5Var;
        }
        this.b = nv5Var.n();
        this.c = null;
        this.d = e16.e;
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
            this.d = ((vu5) entry.getValue()).n();
        }
        Object obj = this.c;
        Objects.requireNonNull(obj);
        return new wu5(obj, this.d.next());
    }
}
